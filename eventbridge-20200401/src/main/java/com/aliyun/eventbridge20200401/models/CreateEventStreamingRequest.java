// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eventbridge20200401.models;

import com.aliyun.tea.*;

public class CreateEventStreamingRequest extends TeaModel {
    /**
     * <p>The description of the event stream.</p>
     * 
     * <strong>example:</strong>
     * <p>rocketmq2mns</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the event stream.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my_streaming</p>
     */
    @NameInMap("EventStreamingName")
    public String eventStreamingName;

    /**
     * <p>The event filtering rule. If you do not specify this parameter, all events are matched.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     * &quot;source&quot;: [
     * {
     * &quot;prefix&quot;: &quot;acs:mns&quot;
     * }
     * ],
     * &quot;type&quot;: [
     * {
     * &quot;prefix&quot;: &quot;mns:Queue&quot;
     * }
     * ],
     * &quot;subject&quot;: [
     * {
     * &quot;prefix&quot;: &quot;acs:mns:cn-hangzhou:123456789098****:queues/zeus&quot;
     * }
     * ]
     * }</p>
     */
    @NameInMap("FilterPattern")
    public String filterPattern;

    /**
     * <p>The common JSON Configurations for the event provider. This parameter is mutually exclusive with Source.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;value&quot;}</p>
     */
    @NameInMap("Metadata")
    public String metadata;

    /**
     * <p>The resource group ID. If you do not specify this parameter, the created event stream belongs to the default resource group of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmxazb4ph6aiy****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The runtime environment parameters.</p>
     */
    @NameInMap("RunOptions")
    public CreateEventStreamingRequestRunOptions runOptions;

    /**
     * <p>The event target. You must select one and only one Sink type to configure.</p>
     */
    @NameInMap("Sink")
    public CreateEventStreamingRequestSink sink;

    /**
     * <p>The event provider. You must select exactly one source type and configure its parameters.</p>
     */
    @NameInMap("Source")
    public CreateEventStreamingRequestSource source;

    /**
     * <p>The list of tags. You can specify up to 20 tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<CreateEventStreamingRequestTags> tags;

    /**
     * <p>The transform configurations.</p>
     */
    @NameInMap("Transforms")
    public java.util.List<CreateEventStreamingRequestTransforms> transforms;

    public static CreateEventStreamingRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateEventStreamingRequest self = new CreateEventStreamingRequest();
        return TeaModel.build(map, self);
    }

    public CreateEventStreamingRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateEventStreamingRequest setEventStreamingName(String eventStreamingName) {
        this.eventStreamingName = eventStreamingName;
        return this;
    }
    public String getEventStreamingName() {
        return this.eventStreamingName;
    }

    public CreateEventStreamingRequest setFilterPattern(String filterPattern) {
        this.filterPattern = filterPattern;
        return this;
    }
    public String getFilterPattern() {
        return this.filterPattern;
    }

    public CreateEventStreamingRequest setMetadata(String metadata) {
        this.metadata = metadata;
        return this;
    }
    public String getMetadata() {
        return this.metadata;
    }

    public CreateEventStreamingRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateEventStreamingRequest setRunOptions(CreateEventStreamingRequestRunOptions runOptions) {
        this.runOptions = runOptions;
        return this;
    }
    public CreateEventStreamingRequestRunOptions getRunOptions() {
        return this.runOptions;
    }

    public CreateEventStreamingRequest setSink(CreateEventStreamingRequestSink sink) {
        this.sink = sink;
        return this;
    }
    public CreateEventStreamingRequestSink getSink() {
        return this.sink;
    }

    public CreateEventStreamingRequest setSource(CreateEventStreamingRequestSource source) {
        this.source = source;
        return this;
    }
    public CreateEventStreamingRequestSource getSource() {
        return this.source;
    }

    public CreateEventStreamingRequest setTags(java.util.List<CreateEventStreamingRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<CreateEventStreamingRequestTags> getTags() {
        return this.tags;
    }

    public CreateEventStreamingRequest setTransforms(java.util.List<CreateEventStreamingRequestTransforms> transforms) {
        this.transforms = transforms;
        return this;
    }
    public java.util.List<CreateEventStreamingRequestTransforms> getTransforms() {
        return this.transforms;
    }

    public static class CreateEventStreamingRequestRunOptionsBatchWindow extends TeaModel {
        /**
         * <p>The maximum number of events that the window can accommodate. When this threshold is reached, the data in the window is pushed downstream. If multiple windows are configured, the push is triggered when any of the windows reaches the threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("CountBasedWindow")
        public Integer countBasedWindow;

        /**
         * <p>The maximum time range in seconds for events that the window can accommodate. When this threshold is reached, the data in the window is pushed downstream. If multiple windows are configured, the push is triggered when any of the windows reaches the threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TimeBasedWindow")
        public Integer timeBasedWindow;

        public static CreateEventStreamingRequestRunOptionsBatchWindow build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestRunOptionsBatchWindow self = new CreateEventStreamingRequestRunOptionsBatchWindow();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestRunOptionsBatchWindow setCountBasedWindow(Integer countBasedWindow) {
            this.countBasedWindow = countBasedWindow;
            return this;
        }
        public Integer getCountBasedWindow() {
            return this.countBasedWindow;
        }

        public CreateEventStreamingRequestRunOptionsBatchWindow setTimeBasedWindow(Integer timeBasedWindow) {
            this.timeBasedWindow = timeBasedWindow;
            return this;
        }
        public Integer getTimeBasedWindow() {
            return this.timeBasedWindow;
        }

    }

    public static class CreateEventStreamingRequestRunOptionsBusinessOption extends TeaModel {
        /**
         * <p>The business mode.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;BusinessMode&quot;</p>
         */
        @NameInMap("BusinessMode")
        public String businessMode;

        /**
         * <p>The maximum number of capacity units.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxCapacityUnitCount")
        public Long maxCapacityUnitCount;

        /**
         * <p>The minimum number of capacity units.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MinCapacityUnitCount")
        public Long minCapacityUnitCount;

        public static CreateEventStreamingRequestRunOptionsBusinessOption build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestRunOptionsBusinessOption self = new CreateEventStreamingRequestRunOptionsBusinessOption();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestRunOptionsBusinessOption setBusinessMode(String businessMode) {
            this.businessMode = businessMode;
            return this;
        }
        public String getBusinessMode() {
            return this.businessMode;
        }

        public CreateEventStreamingRequestRunOptionsBusinessOption setMaxCapacityUnitCount(Long maxCapacityUnitCount) {
            this.maxCapacityUnitCount = maxCapacityUnitCount;
            return this;
        }
        public Long getMaxCapacityUnitCount() {
            return this.maxCapacityUnitCount;
        }

        public CreateEventStreamingRequestRunOptionsBusinessOption setMinCapacityUnitCount(Long minCapacityUnitCount) {
            this.minCapacityUnitCount = minCapacityUnitCount;
            return this;
        }
        public Long getMinCapacityUnitCount() {
            return this.minCapacityUnitCount;
        }

    }

    public static class CreateEventStreamingRequestRunOptionsDeadLetterQueue extends TeaModel {
        /**
         * <p>The ARN of the dead-letter queue.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::131733464781****:role/rdstoecsassumekms</p>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The network configuration. Default value: Default. For a VPC network, the value is PublicNetwork.</p>
         * 
         * <strong>example:</strong>
         * <p>Default</p>
         */
        @NameInMap("Network")
        public String network;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestRunOptionsDeadLetterQueue build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestRunOptionsDeadLetterQueue self = new CreateEventStreamingRequestRunOptionsDeadLetterQueue();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestRunOptionsDeadLetterQueue setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public CreateEventStreamingRequestRunOptionsDeadLetterQueue setNetwork(String network) {
            this.network = network;
            return this;
        }
        public String getNetwork() {
            return this.network;
        }

        public CreateEventStreamingRequestRunOptionsDeadLetterQueue setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestRunOptionsDeadLetterQueue setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestRunOptionsDeadLetterQueue setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestRunOptionsRetryStrategy extends TeaModel {
        /**
         * <p>The maximum retry time.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("MaximumEventAgeInSeconds")
        public Long maximumEventAgeInSeconds;

        /**
         * <p>The maximum number of retry attempts.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("MaximumRetryAttempts")
        public Long maximumRetryAttempts;

        /**
         * <p>The retry strategy. Valid values:</p>
         * <ul>
         * <li>BACKOFF_RETRY: Backoff retry.</li>
         * <li>EXPONENTIAL_DECAY_RETRY: Exponential decay retry.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BACKOFF_RETRY</p>
         */
        @NameInMap("PushRetryStrategy")
        public String pushRetryStrategy;

        public static CreateEventStreamingRequestRunOptionsRetryStrategy build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestRunOptionsRetryStrategy self = new CreateEventStreamingRequestRunOptionsRetryStrategy();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestRunOptionsRetryStrategy setMaximumEventAgeInSeconds(Long maximumEventAgeInSeconds) {
            this.maximumEventAgeInSeconds = maximumEventAgeInSeconds;
            return this;
        }
        public Long getMaximumEventAgeInSeconds() {
            return this.maximumEventAgeInSeconds;
        }

        public CreateEventStreamingRequestRunOptionsRetryStrategy setMaximumRetryAttempts(Long maximumRetryAttempts) {
            this.maximumRetryAttempts = maximumRetryAttempts;
            return this;
        }
        public Long getMaximumRetryAttempts() {
            return this.maximumRetryAttempts;
        }

        public CreateEventStreamingRequestRunOptionsRetryStrategy setPushRetryStrategy(String pushRetryStrategy) {
            this.pushRetryStrategy = pushRetryStrategy;
            return this;
        }
        public String getPushRetryStrategy() {
            return this.pushRetryStrategy;
        }

    }

    public static class CreateEventStreamingRequestRunOptions extends TeaModel {
        /**
         * <p>The batching window.</p>
         */
        @NameInMap("BatchWindow")
        public CreateEventStreamingRequestRunOptionsBatchWindow batchWindow;

        /**
         * <p>The business options.</p>
         */
        @NameInMap("BusinessOption")
        public CreateEventStreamingRequestRunOptionsBusinessOption businessOption;

        /**
         * <p>Specifies whether to enable the dead-letter queue. By default, the dead-letter queue is disabled, and messages that exceed the retry policy are discarded.</p>
         */
        @NameInMap("DeadLetterQueue")
        public CreateEventStreamingRequestRunOptionsDeadLetterQueue deadLetterQueue;

        /**
         * <p>The error tolerance policy. Valid values:</p>
         * <ul>
         * <li>NONE: Does not tolerate errors.</li>
         * <li>ALL: Tolerates all errors.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("ErrorsTolerance")
        public String errorsTolerance;

        /**
         * <p>The concurrency.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("MaximumTasks")
        public Long maximumTasks;

        /**
         * <p>The retry strategy used when event pushing fails.</p>
         */
        @NameInMap("RetryStrategy")
        public CreateEventStreamingRequestRunOptionsRetryStrategy retryStrategy;

        /**
         * <p>The throttling value.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Throttling")
        public Integer throttling;

        public static CreateEventStreamingRequestRunOptions build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestRunOptions self = new CreateEventStreamingRequestRunOptions();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestRunOptions setBatchWindow(CreateEventStreamingRequestRunOptionsBatchWindow batchWindow) {
            this.batchWindow = batchWindow;
            return this;
        }
        public CreateEventStreamingRequestRunOptionsBatchWindow getBatchWindow() {
            return this.batchWindow;
        }

        public CreateEventStreamingRequestRunOptions setBusinessOption(CreateEventStreamingRequestRunOptionsBusinessOption businessOption) {
            this.businessOption = businessOption;
            return this;
        }
        public CreateEventStreamingRequestRunOptionsBusinessOption getBusinessOption() {
            return this.businessOption;
        }

        public CreateEventStreamingRequestRunOptions setDeadLetterQueue(CreateEventStreamingRequestRunOptionsDeadLetterQueue deadLetterQueue) {
            this.deadLetterQueue = deadLetterQueue;
            return this;
        }
        public CreateEventStreamingRequestRunOptionsDeadLetterQueue getDeadLetterQueue() {
            return this.deadLetterQueue;
        }

        public CreateEventStreamingRequestRunOptions setErrorsTolerance(String errorsTolerance) {
            this.errorsTolerance = errorsTolerance;
            return this;
        }
        public String getErrorsTolerance() {
            return this.errorsTolerance;
        }

        public CreateEventStreamingRequestRunOptions setMaximumTasks(Long maximumTasks) {
            this.maximumTasks = maximumTasks;
            return this;
        }
        public Long getMaximumTasks() {
            return this.maximumTasks;
        }

        public CreateEventStreamingRequestRunOptions setRetryStrategy(CreateEventStreamingRequestRunOptionsRetryStrategy retryStrategy) {
            this.retryStrategy = retryStrategy;
            return this;
        }
        public CreateEventStreamingRequestRunOptionsRetryStrategy getRetryStrategy() {
            return this.retryStrategy;
        }

        public CreateEventStreamingRequestRunOptions setThrottling(Integer throttling) {
            this.throttling = throttling;
            return this;
        }
        public Integer getThrottling() {
            return this.throttling;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic extends TeaModel {
        /**
         * <p>The transformation type.
         * CONSTANT: Fixed value.
         * JSONPATH: Extracted from upstream based on the path.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;DynamicTopic&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message headers.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Headers&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message key.</p>
         * 
         * <strong>example:</strong>
         * <p>key</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-mw43*****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey extends TeaModel {
        /**
         * <p>[Required] The Alibaba Cloud Resource Name (ARN) of the KMS resource that stores the SSL private key. This ARN is used to locate the KMS instance that stores the client private key. Format example: &quot;acs:kms:cn-hangzhou:123456789:secret/ssl-keystore-key-xxxx&quot;. To obtain the ARN, view the ARN information of the corresponding key in the KMS console.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;KmsArn&quot;</p>
         */
        @NameInMap("KmsArn")
        public String kmsArn;

        /**
         * <p>[KMS KV mode] The key name in the KMS secret. When the secret stored in KMS uses a key-value pair (KV) structure, specify this parameter to indicate the key that corresponds to the SSL private key. Example: If the KMS secret is &quot;{&quot;ssl_keystore_key&quot;:&quot;-----BEGIN PRIVATE KEY-----...&quot;,&quot;ssl_truststore_key&quot;:&quot;...&quot;}&quot;, enter &quot;ssl_keystore_key&quot;. If the KMS secret uses the plaintext mode (directly storing the PEM content of the private key), leave this parameter empty.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;KmsSecretValueKey&quot;</p>
         */
        @NameInMap("KmsSecretValueKey")
        public String kmsSecretValueKey;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey setKmsArn(String kmsArn) {
            this.kmsArn = kmsArn;
            return this;
        }
        public String getKmsArn() {
            return this.kmsArn;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey setKmsSecretValueKey(String kmsSecretValueKey) {
            this.kmsSecretValueKey = kmsSecretValueKey;
            return this;
        }
        public String getKmsSecretValueKey() {
            return this.kmsSecretValueKey;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vbr-8vb835n3zf9shwl****mp</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message body.</p>
         * 
         * <strong>example:</strong>
         * <p>$.data.content</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-2ze7u5i17mbqtx1p****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId self = new CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheKafkaParameters extends TeaModel {
        /**
         * <p>The Kafka write acknowledgment mode. Valid values:</p>
         * <ul>
         * <li>acks=0: No response from the server is required. Performance is high, but the risk of data loss is high.</li>
         * <li>acks=1: A response is returned after the primary node writes the data successfully. Performance and risk of data loss are medium. Data may be lost if the primary node goes down.</li>
         * <li>acks=all: A response is returned only after the primary node writes the data successfully and the secondary nodes synchronize the data. Performance is low, but data is secure. Data is lost only if both the primary and secondary nodes go down.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        @NameInMap("Acks")
        public String acks;

        /**
         * <p>The initial endpoints for the Kafka cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Bootstraps&quot;</p>
         */
        @NameInMap("Bootstraps")
        public String bootstraps;

        /**
         * <p>The compression type.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;CompressionType&quot;</p>
         */
        @NameInMap("CompressionType")
        public String compressionType;

        /**
         * <p>The target topic policy for message routing. If both the Topic and DynamicTopic parameters are specified, the value of the DynamicTopic parameter takes precedence. The following two configuration modes are supported:
         *     1. <strong>Static constant mode</strong>: Directly enter a fixed topic name string (for example, &quot;order_created&quot;). All messages are sent to this topic.
         *     2. <strong>Dynamic extraction mode</strong>: Enter a standard JSONPath expression (for example, &quot;$.user.id&quot; or &quot;$.metadata.category&quot;). The system parses the upstream message body and extracts the value of the matched field as the target topic name.</p>
         */
        @NameInMap("DynamicTopic")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic dynamicTopic;

        /**
         * <p>The message headers.</p>
         */
        @NameInMap("Headers")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders headers;

        /**
         * <p>The message key.</p>
         */
        @NameInMap("Key")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey key;

        /**
         * <p>The network type.</p>
         */
        @NameInMap("NetworkType")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType networkType;

        /**
         * <p>The SASL authentication mechanism of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SaslMechanism&quot;</p>
         */
        @NameInMap("SaslMechanism")
        public String saslMechanism;

        /**
         * <p>The SASL password of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>yourPassword</p>
         */
        @NameInMap("SaslPassword")
        public String saslPassword;

        /**
         * <p>The SASL username of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SaslUser&quot;</p>
         */
        @NameInMap("SaslUser")
        public String saslUser;

        /**
         * <p>The security group ID.</p>
         */
        @NameInMap("SecurityGroupId")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId securityGroupId;

        /**
         * <p>The security protocol type of Kafka. Valid values:</p>
         * <ul>
         * <li>SASL_SSL</li>
         * <li>PLAINTEXT</li>
         * <li>SASL_PLAINTEXT</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SASL_SSL</p>
         */
        @NameInMap("SecurityProtocol")
        public String securityProtocol;

        /**
         * <p>[Required for encrypted private keys] The password for the Kafka client private key. This password is required when the client private key is encrypted and protected by a password (that is, the PEM file contains the &quot;Proc-Type: 4,ENCRYPTED&quot; or &quot;ENCRYPTED&quot; marker). Leave this parameter empty if the private key is not encrypted. Note: This password is used only to decrypt the private key and is not related to Kafka authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>yourPassword</p>
         */
        @NameInMap("SslKeyPassword")
        public String sslKeyPassword;

        /**
         * <p>[Required for mutual authentication] The Kafka client certificate chain. This parameter is required when mutual SSL authentication (ssl.client.auth=required) is enabled on the Kafka server. Format requirements: Base64-encoded PEM format, including the client certificate and the complete certificate chain. The client certificate must be placed first, followed by intermediate CA certificates. The root CA certificate is optional. Note: Ensure that the content of each PEM file starts with &quot;-----BEGIN CERTIFICATE-----&quot; and ends with &quot;-----END CERTIFICATE-----&quot; before you concatenate and encode them in Base64.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SslKeystoreCertificateChain&quot;</p>
         */
        @NameInMap("SslKeystoreCertificateChain")
        public String sslKeystoreCertificateChain;

        /**
         * <p>[Required for bidirectional authentication] The SSL private key configuration object. When bidirectional SSL authentication is enabled on the Kafka server, you must provide the client private key. The key only supports the KMS pattern: specify the Key Management Service (KMS) EPS resource that stores the private key by using KmsArn. The system retrieves the private key content from KMS only in memory, which provides higher security. Configuration example: {&quot;KmsArn&quot;: &quot;acs:kms:cn-hangzhou:123456789:secret/ssl-key-xxxx&quot;, &quot;KmsSecretValueKey&quot;: &quot;keystore_private_key&quot;}.</p>
         */
        @NameInMap("SslKeystoreKey")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey sslKeystoreKey;

        /**
         * <p>[Required for SSL scenarios] The Kafka server trust certificate. It is used to authenticate the validity of the Kafka broker SSL certificate and prevent man-in-the-middle attacks. Format requirement: PEM format with Base64 encoding, which typically includes the CA certificate or the server certificate of the Kafka server. Example: Perform Base64 encoding on the content of the CA certificate PEM file (ensure that it starts with &quot;-----BEGIN CERTIFICATE-----&quot; and ends with &quot;-----END CERTIFICATE-----&quot;). If Kafka uses a self-signed certificate, you must provide the CA certificate that issued the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SslTruststoreCertificates&quot;</p>
         */
        @NameInMap("SslTruststoreCertificates")
        public String sslTruststoreCertificates;

        /**
         * <p>The topic name.</p>
         * 
         * <strong>example:</strong>
         * <p>LTC_CACHE_PRD</p>
         */
        @NameInMap("Topic")
        public String topic;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         */
        @NameInMap("VSwitchIds")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds vSwitchIds;

        /**
         * <p>The message body.</p>
         */
        @NameInMap("Value")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue value;

        /**
         * <p>The VPC ID.</p>
         */
        @NameInMap("VpcId")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId vpcId;

        public static CreateEventStreamingRequestSinkSinkApacheKafkaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheKafkaParameters self = new CreateEventStreamingRequestSinkSinkApacheKafkaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setAcks(String acks) {
            this.acks = acks;
            return this;
        }
        public String getAcks() {
            return this.acks;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setBootstraps(String bootstraps) {
            this.bootstraps = bootstraps;
            return this;
        }
        public String getBootstraps() {
            return this.bootstraps;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setCompressionType(String compressionType) {
            this.compressionType = compressionType;
            return this;
        }
        public String getCompressionType() {
            return this.compressionType;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setDynamicTopic(CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic dynamicTopic) {
            this.dynamicTopic = dynamicTopic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersDynamicTopic getDynamicTopic() {
            return this.dynamicTopic;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setHeaders(CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders headers) {
            this.headers = headers;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersHeaders getHeaders() {
            return this.headers;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setKey(CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey key) {
            this.key = key;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersKey getKey() {
            return this.key;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setNetworkType(CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType networkType) {
            this.networkType = networkType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersNetworkType getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSaslMechanism(String saslMechanism) {
            this.saslMechanism = saslMechanism;
            return this;
        }
        public String getSaslMechanism() {
            return this.saslMechanism;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSaslPassword(String saslPassword) {
            this.saslPassword = saslPassword;
            return this;
        }
        public String getSaslPassword() {
            return this.saslPassword;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSaslUser(String saslUser) {
            this.saslUser = saslUser;
            return this;
        }
        public String getSaslUser() {
            return this.saslUser;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSecurityGroupId(CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSecurityGroupId getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSecurityProtocol(String securityProtocol) {
            this.securityProtocol = securityProtocol;
            return this;
        }
        public String getSecurityProtocol() {
            return this.securityProtocol;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSslKeyPassword(String sslKeyPassword) {
            this.sslKeyPassword = sslKeyPassword;
            return this;
        }
        public String getSslKeyPassword() {
            return this.sslKeyPassword;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSslKeystoreCertificateChain(String sslKeystoreCertificateChain) {
            this.sslKeystoreCertificateChain = sslKeystoreCertificateChain;
            return this;
        }
        public String getSslKeystoreCertificateChain() {
            return this.sslKeystoreCertificateChain;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSslKeystoreKey(CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey sslKeystoreKey) {
            this.sslKeystoreKey = sslKeystoreKey;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersSslKeystoreKey getSslKeystoreKey() {
            return this.sslKeystoreKey;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setSslTruststoreCertificates(String sslTruststoreCertificates) {
            this.sslTruststoreCertificates = sslTruststoreCertificates;
            return this;
        }
        public String getSslTruststoreCertificates() {
            return this.sslTruststoreCertificates;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setVSwitchIds(CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVSwitchIds getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setValue(CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue value) {
            this.value = value;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersValue getValue() {
            return this.value;
        }

        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters setVpcId(CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParametersVpcId getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1670656652009</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp self = new CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Group&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup self = new CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The topic name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-topic</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic self = new CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters extends TeaModel {
        /**
         * <p>The timestamp of the consumption checkpoint.</p>
         */
        @NameInMap("ConsumeTimestamp")
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp consumeTimestamp;

        /**
         * <p>The consumer group.</p>
         */
        @NameInMap("Group")
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup group;

        /**
         * <p>The endpoint of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>reg****-vpc.cn-zhangjiakou.aliyuncs.com</p>
         */
        @NameInMap("InstanceEndpoint")
        public String instanceEndpoint;

        /**
         * <p>The password of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("InstancePassword")
        public String instancePassword;

        /**
         * <p>The username of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("InstanceUsername")
        public String instanceUsername;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The topic name.</p>
         */
        @NameInMap("Topic")
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic topic;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;VSwitchId&quot;</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters self = new CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setConsumeTimestamp(CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp consumeTimestamp) {
            this.consumeTimestamp = consumeTimestamp;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersConsumeTimestamp getConsumeTimestamp() {
            return this.consumeTimestamp;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setGroup(CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup group) {
            this.group = group;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersGroup getGroup() {
            return this.group;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setInstanceEndpoint(String instanceEndpoint) {
            this.instanceEndpoint = instanceEndpoint;
            return this;
        }
        public String getInstanceEndpoint() {
            return this.instanceEndpoint;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setInstancePassword(String instancePassword) {
            this.instancePassword = instancePassword;
            return this;
        }
        public String getInstancePassword() {
            return this.instancePassword;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setInstanceUsername(String instanceUsername) {
            this.instanceUsername = instanceUsername;
            return this;
        }
        public String getInstanceUsername() {
            return this.instanceUsername;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setTopic(CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic topic) {
            this.topic = topic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParametersTopic getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters extends TeaModel {
        /**
         * <p>The connector configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *           &quot;connector.class&quot;: &quot;com.mongodb.kafka.connect.MongoSinkConnector&quot;,
         *           &quot;tasks.max&quot;: &quot;1&quot;,
         *           &quot;topics&quot;: &quot;sourceA,sourceB&quot;
         *         }</p>
         */
        @NameInMap("Config")
        public java.util.Map<String, ?> config;

        /**
         * <p>The name of the connector.</p>
         * 
         * <strong>example:</strong>
         * <p>mongo-sink</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters self = new CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters setConfig(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }
        public java.util.Map<String, ?> getConfig() {
            return this.config;
        }

        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters extends TeaModel {
        /**
         * <p>The download URL of the OSS file.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;<a href="https://examplebucket.oss-cn-hangzhou.aliyuncs.com/testDoc/Old_Homebrew/2024-06-26%2022%3A34%3A08/opt/homebrew/homebrew/Library/Homebrew/test/support/fixtures/cask/AppWithBinary.zip?OSSAccessKeyId=ri&Expires=1725539627&Signature=rb8q3OpV2i3gZJ">https://examplebucket.oss-cn-hangzhou.aliyuncs.com/testDoc/Old_Homebrew/2024-06-26%2022%3A34%3A08/opt/homebrew/homebrew/Library/Homebrew/test/support/fixtures/cask/AppWithBinary.zip?OSSAccessKeyId=ri&amp;Expires=1725539627&amp;Signature=rb8q3OpV2i3gZJ</a>&quot;</p>
         */
        @NameInMap("ConnectorPackageUrl")
        public String connectorPackageUrl;

        /**
         * <p>Parses the properties file in the current ZIP package.</p>
         */
        @NameInMap("ConnectorParameters")
        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters connectorParameters;

        /**
         * <p>The instance configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         &quot;group.id&quot;: &quot;connect-eb-cluster-KAFKA_CONNECTORC&quot;,
         *         &quot;offset.storage.topic&quot;: &quot;connect-eb-offset-KAFKA_CONNECTOR_yjqC8K5ewC&quot;,
         *         &quot;config.storage.topic&quot;: &quot;connect-eb-config-KAFKA_CONNECTOR_yjqC8K5ewC&quot;,
         *         &quot;status.storage.topic&quot;: &quot;connect-eb-status-KAFKA_CONNECTOR_yjqC8K5ewC&quot;,
         *         &quot;consumer.group.id&quot;: &quot;connector-eb-cluster-KAFKA_CONNECTOR_yjqC8K5ewC-mongo-sink&quot;,
         *         &quot;bootstrap.servers&quot;: &quot;alikafka-post:9092&quot;
         *       }</p>
         */
        @NameInMap("WorkerParameters")
        public java.util.Map<String, ?> workerParameters;

        public static CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters self = new CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters setConnectorPackageUrl(String connectorPackageUrl) {
            this.connectorPackageUrl = connectorPackageUrl;
            return this;
        }
        public String getConnectorPackageUrl() {
            return this.connectorPackageUrl;
        }

        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters setConnectorParameters(CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters connectorParameters) {
            this.connectorParameters = connectorParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParametersConnectorParameters getConnectorParameters() {
            return this.connectorParameters;
        }

        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters setWorkerParameters(java.util.Map<String, ?> workerParameters) {
            this.workerParameters = workerParameters;
            return this;
        }
        public java.util.Map<String, ?> getWorkerParameters() {
            return this.workerParameters;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters extends TeaModel {
        /**
         * <p>The instance ID of Message Queue for Apache Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>90be1f96-4229-4535-bb76-34b4f6fb2b71</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        public static CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters self = new CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The attribute name.</p>
         * 
         * <strong>example:</strong>
         * <p>content</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName self = new CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The DashVector attribute type.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType self = new CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>JSONPATH</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>${content}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The attribute value.</p>
         * 
         * <strong>example:</strong>
         * <p>$.data.content</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue self = new CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters extends TeaModel {
        /**
         * <p>The attribute name.</p>
         */
        @NameInMap("Name")
        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName name;

        /**
         * <p>The DashVector attribute type.</p>
         */
        @NameInMap("Type")
        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType type;

        /**
         * <p>The attribute value.</p>
         */
        @NameInMap("Value")
        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters self = new CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters setName(CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName name) {
            this.name = name;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersName getName() {
            return this.name;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters setType(CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType type) {
            this.type = type;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersType getType() {
            return this.type;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters setValue(CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue value) {
            this.value = value;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParametersValue getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersPartition extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>${partition}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <ul>
         * <li>When Form is set to CONSTANT: the constant value.</li>
         * <li>When Form is set to JSONPATH: the content extracted by using JSONPath.<blockquote>
         * <p>The Value field cannot exceed 10,240 characters.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersPartition build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersPartition self = new CreateEventStreamingRequestSinkSinkDashVectorParametersPartition();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersPartition setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersPartition setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersPartition setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>JSONPATH</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The primary key ID template. This field is required only when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${ID}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <ul>
         * <li>When Form is set to JSONPATH: the content extracted by using JSONPath.</li>
         * <li>When Form is set to TEMPLATE: the template variable.<blockquote>
         * <p>The Value field cannot exceed 10,240 characters.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>$.data.requestId</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId self = new CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParametersVector extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>JSONPATH</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>${vector}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The content extracted by using JSONPath.</p>
         * <blockquote>
         * <p>The Value field cannot exceed 10,240 characters.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>$.data.messageBody</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDashVectorParametersVector build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParametersVector self = new CreateEventStreamingRequestSinkSinkDashVectorParametersVector();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersVector setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersVector setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParametersVector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDashVectorParameters extends TeaModel {
        /**
         * <p>The API key created in the DashVector console.</p>
         * 
         * <strong>example:</strong>
         * <p>Q34nExQH7sQ****</p>
         */
        @NameInMap("ApiKey")
        public String apiKey;

        /**
         * <p>The name of the collection.</p>
         * 
         * <strong>example:</strong>
         * <p>collection1</p>
         */
        @NameInMap("Collection")
        public String collection;

        /**
         * <p>The schema field definition of the table item when inserting data into DashVector. The result after event content transformation must be in JSON format.</p>
         */
        @NameInMap("DashVectorSchemaParameters")
        public java.util.List<CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters> dashVectorSchemaParameters;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vrs-cn-lbj3ru1***</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PublicNetwork</p>
         */
        @NameInMap("Network")
        public String network;

        /**
         * <p>The operation type for the DashVector database.</p>
         * 
         * <strong>example:</strong>
         * <p>Upsert</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The partition. Default value: default.</p>
         */
        @NameInMap("Partition")
        public CreateEventStreamingRequestSinkSinkDashVectorParametersPartition partition;

        /**
         * <p>The primary key ID used when inserting or deleting records.</p>
         * <blockquote>
         * <p>If this field is left empty, a random primary key ID is used.</p>
         * </blockquote>
         */
        @NameInMap("PrimaryKeyId")
        public CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId primaryKeyId;

        /**
         * <p>The vector inserted into the DashVector record.</p>
         */
        @NameInMap("Vector")
        public CreateEventStreamingRequestSinkSinkDashVectorParametersVector vector;

        public static CreateEventStreamingRequestSinkSinkDashVectorParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDashVectorParameters self = new CreateEventStreamingRequestSinkSinkDashVectorParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setApiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }
        public String getApiKey() {
            return this.apiKey;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setCollection(String collection) {
            this.collection = collection;
            return this;
        }
        public String getCollection() {
            return this.collection;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setDashVectorSchemaParameters(java.util.List<CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters> dashVectorSchemaParameters) {
            this.dashVectorSchemaParameters = dashVectorSchemaParameters;
            return this;
        }
        public java.util.List<CreateEventStreamingRequestSinkSinkDashVectorParametersDashVectorSchemaParameters> getDashVectorSchemaParameters() {
            return this.dashVectorSchemaParameters;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setNetwork(String network) {
            this.network = network;
            return this;
        }
        public String getNetwork() {
            return this.network;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setPartition(CreateEventStreamingRequestSinkSinkDashVectorParametersPartition partition) {
            this.partition = partition;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParametersPartition getPartition() {
            return this.partition;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setPrimaryKeyId(CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId primaryKeyId) {
            this.primaryKeyId = primaryKeyId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParametersPrimaryKeyId getPrimaryKeyId() {
            return this.primaryKeyId;
        }

        public CreateEventStreamingRequestSinkSinkDashVectorParameters setVector(CreateEventStreamingRequestSinkSinkDashVectorParametersVector vector) {
            this.vector = vector;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParametersVector getVector() {
            return this.vector;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParametersBody extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>ORIGINAL</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The record content template for the BLOB type.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDataHubParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParametersBody self = new CreateEventStreamingRequestSinkSinkDataHubParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParametersProject extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the DataHub project.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-project</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDataHubParametersProject build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParametersProject self = new CreateEventStreamingRequestSinkSinkDataHubParametersProject();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersProject setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersProject setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersProject setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParametersRoleName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the task role.</p>
         * 
         * <strong>example:</strong>
         * <p>test-role</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDataHubParametersRoleName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParametersRoleName self = new CreateEventStreamingRequestSinkSinkDataHubParametersRoleName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersRoleName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersRoleName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersRoleName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParametersTopic extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the DataHub topic.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-topic</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDataHubParametersTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParametersTopic self = new CreateEventStreamingRequestSinkSinkDataHubParametersTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;k1&quot;:&quot;${k1}&quot;,&quot;k2&quot;:&quot;${k2}&quot;}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The topic content schema for the TUPLE type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;k1&quot;:&quot;value1&quot;,&quot;k2&quot;:&quot;value2&quot;}</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema self = new CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParametersTopicType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The topic type. Valid values:                     </p>
         * <ul>
         * <li>TUPLE</li>
         * <li>BLOB</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TUPLE</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDataHubParametersTopicType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParametersTopicType self = new CreateEventStreamingRequestSinkSinkDataHubParametersTopicType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDataHubParameters extends TeaModel {
        /**
         * <p>The record content template for the BLOB type.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkDataHubParametersBody body;

        /**
         * <p>The name of the DataHub project.</p>
         */
        @NameInMap("Project")
        public CreateEventStreamingRequestSinkSinkDataHubParametersProject project;

        /**
         * <p>The name of the task role.</p>
         */
        @NameInMap("RoleName")
        public CreateEventStreamingRequestSinkSinkDataHubParametersRoleName roleName;

        /**
         * <p>The name of the DataHub topic.</p>
         */
        @NameInMap("Topic")
        public CreateEventStreamingRequestSinkSinkDataHubParametersTopic topic;

        /**
         * <p>The topic content schema for the TUPLE type.</p>
         */
        @NameInMap("TopicSchema")
        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema topicSchema;

        /**
         * <p>The topic type. Valid values:                 </p>
         * <ul>
         * <li>TUPLE</li>
         * <li>BLOB</li>
         * </ul>
         */
        @NameInMap("TopicType")
        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicType topicType;

        public static CreateEventStreamingRequestSinkSinkDataHubParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDataHubParameters self = new CreateEventStreamingRequestSinkSinkDataHubParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDataHubParameters setBody(CreateEventStreamingRequestSinkSinkDataHubParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParameters setProject(CreateEventStreamingRequestSinkSinkDataHubParametersProject project) {
            this.project = project;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParametersProject getProject() {
            return this.project;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParameters setRoleName(CreateEventStreamingRequestSinkSinkDataHubParametersRoleName roleName) {
            this.roleName = roleName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParametersRoleName getRoleName() {
            return this.roleName;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParameters setTopic(CreateEventStreamingRequestSinkSinkDataHubParametersTopic topic) {
            this.topic = topic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParametersTopic getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParameters setTopicSchema(CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema topicSchema) {
            this.topicSchema = topicSchema;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicSchema getTopicSchema() {
            return this.topicSchema;
        }

        public CreateEventStreamingRequestSinkSinkDataHubParameters setTopicType(CreateEventStreamingRequestSinkSinkDataHubParametersTopicType topicType) {
            this.topicType = topicType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParametersTopicType getTopicType() {
            return this.topicType;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The BE public HTTP protocol endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;BeHttpEndpoint&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint self = new CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersBody extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message content.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersBody self = new CreateEventStreamingRequestSinkSinkDorisParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersDatabase extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The database.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Database&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersDatabase build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersDatabase self = new CreateEventStreamingRequestSinkSinkDorisParametersDatabase();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersDatabase setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersDatabase setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersDatabase setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The FE HTTP protocol endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;FeHttpEndpoint&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint self = new CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersNetworkType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PublicNetwork</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersNetworkType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersNetworkType self = new CreateEventStreamingRequestSinkSinkDorisParametersNetworkType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersNetworkType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersNetworkType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersNetworkType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersPassword extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>yourPassword</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersPassword build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersPassword self = new CreateEventStreamingRequestSinkSinkDorisParametersPassword();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersPassword setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersPassword setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersPassword setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The MySQL protocol endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;QueryEndpoint&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint self = new CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-mw43*****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId self = new CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersTable extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The destination table.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Table&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersTable build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersTable self = new CreateEventStreamingRequestSinkSinkDorisParametersTable();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersTable setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersTable setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersTable setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersUserName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;UserName&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersUserName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersUserName self = new CreateEventStreamingRequestSinkSinkDorisParametersUserName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersUserName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersUserName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersUserName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vbr-8vb835n3zf9shwl****mp</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds self = new CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParametersVpcId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-2ze7u5i17mbqtx1p****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkDorisParametersVpcId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParametersVpcId self = new CreateEventStreamingRequestSinkSinkDorisParametersVpcId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersVpcId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersVpcId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkDorisParametersVpcId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkDorisParameters extends TeaModel {
        /**
         * <p>The BE public HTTP protocol endpoint.</p>
         */
        @NameInMap("BeHttpEndpoint")
        public CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint beHttpEndpoint;

        /**
         * <p>The message content.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkDorisParametersBody body;

        /**
         * <p>The database.</p>
         */
        @NameInMap("Database")
        public CreateEventStreamingRequestSinkSinkDorisParametersDatabase database;

        /**
         * <p>The FE HTTP protocol endpoint.</p>
         */
        @NameInMap("FeHttpEndpoint")
        public CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint feHttpEndpoint;

        /**
         * <p>The network type.</p>
         */
        @NameInMap("NetworkType")
        public CreateEventStreamingRequestSinkSinkDorisParametersNetworkType networkType;

        /**
         * <p>The password.</p>
         */
        @NameInMap("Password")
        public CreateEventStreamingRequestSinkSinkDorisParametersPassword password;

        /**
         * <p>The MySQL protocol endpoint.</p>
         */
        @NameInMap("QueryEndpoint")
        public CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint queryEndpoint;

        /**
         * <p>The security group.</p>
         */
        @NameInMap("SecurityGroupId")
        public CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId securityGroupId;

        /**
         * <p>The destination table.</p>
         */
        @NameInMap("Table")
        public CreateEventStreamingRequestSinkSinkDorisParametersTable table;

        /**
         * <p>The username.</p>
         */
        @NameInMap("UserName")
        public CreateEventStreamingRequestSinkSinkDorisParametersUserName userName;

        /**
         * <p>The vSwitch.</p>
         */
        @NameInMap("VSwitchIds")
        public CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds vSwitchIds;

        /**
         * <p>The VPC ID.</p>
         */
        @NameInMap("VpcId")
        public CreateEventStreamingRequestSinkSinkDorisParametersVpcId vpcId;

        public static CreateEventStreamingRequestSinkSinkDorisParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkDorisParameters self = new CreateEventStreamingRequestSinkSinkDorisParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setBeHttpEndpoint(CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint beHttpEndpoint) {
            this.beHttpEndpoint = beHttpEndpoint;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersBeHttpEndpoint getBeHttpEndpoint() {
            return this.beHttpEndpoint;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setBody(CreateEventStreamingRequestSinkSinkDorisParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setDatabase(CreateEventStreamingRequestSinkSinkDorisParametersDatabase database) {
            this.database = database;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersDatabase getDatabase() {
            return this.database;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setFeHttpEndpoint(CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint feHttpEndpoint) {
            this.feHttpEndpoint = feHttpEndpoint;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersFeHttpEndpoint getFeHttpEndpoint() {
            return this.feHttpEndpoint;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setNetworkType(CreateEventStreamingRequestSinkSinkDorisParametersNetworkType networkType) {
            this.networkType = networkType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersNetworkType getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setPassword(CreateEventStreamingRequestSinkSinkDorisParametersPassword password) {
            this.password = password;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersPassword getPassword() {
            return this.password;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setQueryEndpoint(CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint queryEndpoint) {
            this.queryEndpoint = queryEndpoint;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersQueryEndpoint getQueryEndpoint() {
            return this.queryEndpoint;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setSecurityGroupId(CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersSecurityGroupId getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setTable(CreateEventStreamingRequestSinkSinkDorisParametersTable table) {
            this.table = table;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersTable getTable() {
            return this.table;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setUserName(CreateEventStreamingRequestSinkSinkDorisParametersUserName userName) {
            this.userName = userName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersUserName getUserName() {
            return this.userName;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setVSwitchIds(CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersVSwitchIds getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSinkSinkDorisParameters setVpcId(CreateEventStreamingRequestSinkSinkDorisParametersVpcId vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParametersVpcId getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue extends TeaModel {
        /**
         * <p>The transformation method, such as JSONPATH.</p>
         * 
         * <strong>example:</strong>
         * <p>JSONPATH</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The extraction path, such as $.data.value.name.</p>
         * 
         * <strong>example:</strong>
         * <p>$.data.value</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue self = new CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules extends TeaModel {
        /**
         * <p>The column name.</p>
         * 
         * <strong>example:</strong>
         * <p>age</p>
         */
        @NameInMap("ColumnName")
        public String columnName;

        /**
         * <p>The column type.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("ColumnType")
        public String columnType;

        /**
         * <p>The extraction rule for the column value.</p>
         */
        @NameInMap("ColumnValue")
        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue columnValue;

        public static CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules self = new CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules setColumnName(String columnName) {
            this.columnName = columnName;
            return this;
        }
        public String getColumnName() {
            return this.columnName;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules setColumnType(String columnType) {
            this.columnType = columnType;
            return this;
        }
        public String getColumnType() {
            return this.columnType;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules setColumnValue(CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue columnValue) {
            this.columnValue = columnValue;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRulesColumnValue getColumnValue() {
            return this.columnValue;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkEventHouseParameters extends TeaModel {
        /**
         * <p>The catalog name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo</p>
         */
        @NameInMap("CatalogName")
        public String catalogName;

        /**
         * <p>The name of the target table.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-table</p>
         */
        @NameInMap("EventTableName")
        public String eventTableName;

        /**
         * <p>The field mapping rules.</p>
         */
        @NameInMap("MappingRules")
        public java.util.List<CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules> mappingRules;

        /**
         * <p>The namespace of the target table.</p>
         * 
         * <strong>example:</strong>
         * <p>name1</p>
         */
        @NameInMap("NamespaceName")
        public String namespaceName;

        public static CreateEventStreamingRequestSinkSinkEventHouseParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkEventHouseParameters self = new CreateEventStreamingRequestSinkSinkEventHouseParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParameters setCatalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }
        public String getCatalogName() {
            return this.catalogName;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParameters setEventTableName(String eventTableName) {
            this.eventTableName = eventTableName;
            return this;
        }
        public String getEventTableName() {
            return this.eventTableName;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParameters setMappingRules(java.util.List<CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules> mappingRules) {
            this.mappingRules = mappingRules;
            return this;
        }
        public java.util.List<CreateEventStreamingRequestSinkSinkEventHouseParametersMappingRules> getMappingRules() {
            return this.mappingRules;
        }

        public CreateEventStreamingRequestSinkSinkEventHouseParameters setNamespaceName(String namespaceName) {
            this.namespaceName = namespaceName;
            return this;
        }
        public String getNamespaceName() {
            return this.namespaceName;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersBody extends TeaModel {
        /**
         * <p>The transformation format. Valid values:</p>
         * <ul>
         * <li>ORIGINAL: complete event</li>
         * <li>JSONPATH: partial event</li>
         * <li>CONSTANT: constant</li>
         * <li>TEMPLATE: template</li>
         * </ul>
         * <p>For more information, see <a href="https://www.alibabacloud.com/help/en/eventbridge/user-guide/event-transformation">https://www.alibabacloud.com/help/en/eventbridge/user-guide/event-transformation</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersBody self = new CreateEventStreamingRequestSinkSinkFcParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersConcurrency extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The delivery concurrency. The minimum value is 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersConcurrency build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersConcurrency self = new CreateEventStreamingRequestSinkSinkFcParametersConcurrency();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersConcurrency setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersConcurrency setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersConcurrency setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersDataFormat extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The data format.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;DataFormat&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersDataFormat build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersDataFormat self = new CreateEventStreamingRequestSinkSinkFcParametersDataFormat();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersDataFormat setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersDataFormat setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersDataFormat setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersFunctionName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The function name.</p>
         * 
         * <strong>example:</strong>
         * <p>myFunction</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersFunctionName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersFunctionName self = new CreateEventStreamingRequestSinkSinkFcParametersFunctionName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersFunctionName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersFunctionName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersFunctionName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersInvocationType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The invocation type. Valid values:</p>
         * <ul>
         * <li>Sync: Synchronous.</li>
         * <li>Async: Asynchronous.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Async</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersInvocationType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersInvocationType self = new CreateEventStreamingRequestSinkSinkFcParametersInvocationType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersInvocationType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersInvocationType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersInvocationType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersQualifier extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The service version.</p>
         * 
         * <strong>example:</strong>
         * <p>LATEST</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersQualifier build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersQualifier self = new CreateEventStreamingRequestSinkSinkFcParametersQualifier();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersQualifier setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersQualifier setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersQualifier setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParametersServiceName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The service name.</p>
         * 
         * <strong>example:</strong>
         * <p>myService</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFcParametersServiceName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParametersServiceName self = new CreateEventStreamingRequestSinkSinkFcParametersServiceName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParametersServiceName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersServiceName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFcParametersServiceName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFcParameters extends TeaModel {
        /**
         * <p>The request body sent to the function.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkFcParametersBody body;

        /**
         * <p>The delivery concurrency. The minimum value is 1.</p>
         */
        @NameInMap("Concurrency")
        public CreateEventStreamingRequestSinkSinkFcParametersConcurrency concurrency;

        /**
         * <p>The data format.</p>
         */
        @NameInMap("DataFormat")
        public CreateEventStreamingRequestSinkSinkFcParametersDataFormat dataFormat;

        /**
         * <p>The function name.</p>
         */
        @NameInMap("FunctionName")
        public CreateEventStreamingRequestSinkSinkFcParametersFunctionName functionName;

        /**
         * <p>The invocation type. Valid values:</p>
         * <ul>
         * <li>Sync: Synchronous.</li>
         * <li>Async: Asynchronous.</li>
         * </ul>
         */
        @NameInMap("InvocationType")
        public CreateEventStreamingRequestSinkSinkFcParametersInvocationType invocationType;

        /**
         * <p>The service version.</p>
         */
        @NameInMap("Qualifier")
        public CreateEventStreamingRequestSinkSinkFcParametersQualifier qualifier;

        /**
         * <p>The service name.</p>
         */
        @NameInMap("ServiceName")
        public CreateEventStreamingRequestSinkSinkFcParametersServiceName serviceName;

        public static CreateEventStreamingRequestSinkSinkFcParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFcParameters self = new CreateEventStreamingRequestSinkSinkFcParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setBody(CreateEventStreamingRequestSinkSinkFcParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setConcurrency(CreateEventStreamingRequestSinkSinkFcParametersConcurrency concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersConcurrency getConcurrency() {
            return this.concurrency;
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setDataFormat(CreateEventStreamingRequestSinkSinkFcParametersDataFormat dataFormat) {
            this.dataFormat = dataFormat;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersDataFormat getDataFormat() {
            return this.dataFormat;
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setFunctionName(CreateEventStreamingRequestSinkSinkFcParametersFunctionName functionName) {
            this.functionName = functionName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersFunctionName getFunctionName() {
            return this.functionName;
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setInvocationType(CreateEventStreamingRequestSinkSinkFcParametersInvocationType invocationType) {
            this.invocationType = invocationType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersInvocationType getInvocationType() {
            return this.invocationType;
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setQualifier(CreateEventStreamingRequestSinkSinkFcParametersQualifier qualifier) {
            this.qualifier = qualifier;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersQualifier getQualifier() {
            return this.qualifier;
        }

        public CreateEventStreamingRequestSinkSinkFcParameters setServiceName(CreateEventStreamingRequestSinkSinkFcParametersServiceName serviceName) {
            this.serviceName = serviceName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParametersServiceName getServiceName() {
            return this.serviceName;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFnfParametersExecutionName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT. Valid values:</p>
         * <ul>
         * <li>JSONPATH: partial event</li>
         * <li>CONSTANT: constant</li>
         * <li>TEMPLATE: template</li>
         * </ul>
         * <p>For more information, see <a href="https://www.alibabacloud.com/help/en/eventbridge/user-guide/event-transformation">https://www.alibabacloud.com/help/en/eventbridge/user-guide/event-transformation</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFnfParametersExecutionName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFnfParametersExecutionName self = new CreateEventStreamingRequestSinkSinkFnfParametersExecutionName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersExecutionName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersExecutionName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersExecutionName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFnfParametersFlowName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the flow.</p>
         * 
         * <strong>example:</strong>
         * <p>test-streaming-fnf</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFnfParametersFlowName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFnfParametersFlowName self = new CreateEventStreamingRequestSinkSinkFnfParametersFlowName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersFlowName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersFlowName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersFlowName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFnfParametersInput extends TeaModel {
        /**
         * <p>The transformation format. Valid values:</p>
         * <ul>
         * <li>ORIGINAL: complete event</li>
         * <li>JSONPATH: partial event</li>
         * <li>CONSTANT: constant</li>
         * <li>TEMPLATE: template</li>
         * </ul>
         * <p>For more information, see <a href="https://www.alibabacloud.com/help/en/eventbridge/user-guide/event-transformation">https://www.alibabacloud.com/help/en/eventbridge/user-guide/event-transformation</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The input for the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFnfParametersInput build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFnfParametersInput self = new CreateEventStreamingRequestSinkSinkFnfParametersInput();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersInput setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersInput setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersInput setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFnfParametersRoleName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The role configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Al<strong><strong>FNF-x</strong></strong></p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkFnfParametersRoleName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFnfParametersRoleName self = new CreateEventStreamingRequestSinkSinkFnfParametersRoleName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersRoleName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersRoleName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkFnfParametersRoleName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkFnfParameters extends TeaModel {
        /**
         * <p>The name of the execution.</p>
         */
        @NameInMap("ExecutionName")
        public CreateEventStreamingRequestSinkSinkFnfParametersExecutionName executionName;

        /**
         * <p>The name of the flow.</p>
         */
        @NameInMap("FlowName")
        public CreateEventStreamingRequestSinkSinkFnfParametersFlowName flowName;

        /**
         * <p>The input for the execution.</p>
         */
        @NameInMap("Input")
        public CreateEventStreamingRequestSinkSinkFnfParametersInput input;

        /**
         * <p>The role configuration.</p>
         */
        @NameInMap("RoleName")
        public CreateEventStreamingRequestSinkSinkFnfParametersRoleName roleName;

        public static CreateEventStreamingRequestSinkSinkFnfParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkFnfParameters self = new CreateEventStreamingRequestSinkSinkFnfParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkFnfParameters setExecutionName(CreateEventStreamingRequestSinkSinkFnfParametersExecutionName executionName) {
            this.executionName = executionName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFnfParametersExecutionName getExecutionName() {
            return this.executionName;
        }

        public CreateEventStreamingRequestSinkSinkFnfParameters setFlowName(CreateEventStreamingRequestSinkSinkFnfParametersFlowName flowName) {
            this.flowName = flowName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFnfParametersFlowName getFlowName() {
            return this.flowName;
        }

        public CreateEventStreamingRequestSinkSinkFnfParameters setInput(CreateEventStreamingRequestSinkSinkFnfParametersInput input) {
            this.input = input;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFnfParametersInput getInput() {
            return this.input;
        }

        public CreateEventStreamingRequestSinkSinkFnfParameters setRoleName(CreateEventStreamingRequestSinkSinkFnfParametersRoleName roleName) {
            this.roleName = roleName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFnfParametersRoleName getRoleName() {
            return this.roleName;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersAcks extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The Kafka write acknowledgment mode. Valid values:</p>
         * <ul>
         * <li>acks=0: No response from the server is required. Performance is high, but the risk of data loss is high.</li>
         * <li>acks=1: A response is returned after the primary node writes the data successfully. Performance and risk of data loss are medium. Data may be lost if the primary node goes down.</li>
         * <li>acks=all: A response is returned only after the primary node writes the data successfully and the secondary nodes synchronize the data. Performance is low, but data is secure. Data is lost only if both the primary and secondary nodes go down.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersAcks build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersAcks self = new CreateEventStreamingRequestSinkSinkKafkaParametersAcks();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersAcks setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersAcks setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersAcks setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic extends TeaModel {
        /**
         * <p>The transformation type.
         * CONSTANT: Fixed value.
         * JSONPATH: Extracted from upstream based on the path.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;DynamicTopic&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic self = new CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersHeaders extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message headers.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Headers&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersHeaders build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersHeaders self = new CreateEventStreamingRequestSinkSinkKafkaParametersHeaders();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersHeaders setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersHeaders setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersHeaders setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>Defaut_1283278472_s****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId self = new CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersKey extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message key.</p>
         * 
         * <strong>example:</strong>
         * <p>key</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersKey self = new CreateEventStreamingRequestSinkSinkKafkaParametersKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersKey setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersKey setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersKey setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersTopic extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the topic.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersTopic self = new CreateEventStreamingRequestSinkSinkKafkaParametersTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParametersValue extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkKafkaParametersValue build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParametersValue self = new CreateEventStreamingRequestSinkSinkKafkaParametersValue();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersValue setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersValue setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParametersValue setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkKafkaParameters extends TeaModel {
        /**
         * <p>The Kafka write acknowledgment mode. Valid values:</p>
         * <ul>
         * <li>acks=0: No response from the server is required. Performance is high, but the risk of data loss is high.</li>
         * <li>acks=1: A response is returned after the primary node writes the data successfully. Performance and risk of data loss are medium. Data may be lost if the primary node goes down.</li>
         * <li>acks=all: A response is returned only after the primary node writes the data successfully and the secondary nodes synchronize the data. Performance is low, but data is secure. Data is lost only if both the primary and secondary nodes go down.</li>
         * </ul>
         */
        @NameInMap("Acks")
        public CreateEventStreamingRequestSinkSinkKafkaParametersAcks acks;

        /**
         * <p>The compression type.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;CompressionType&quot;</p>
         */
        @NameInMap("CompressionType")
        public String compressionType;

        /**
         * <p>The target topic policy for message routing. If both the Topic and DynamicTopic parameters are specified, the value of the DynamicTopic parameter takes precedence. The following two configuration modes are supported:
         *     1. <strong>Static constant mode</strong>: Directly enter a fixed topic name string (for example, &quot;order_created&quot;). All messages are sent to this topic.
         *     2. <strong>Dynamic extraction mode</strong>: Enter a standard JSONPath expression (for example, &quot;$.user.id&quot; or &quot;$.metadata.category&quot;). The system parses the upstream message body and extracts the value of the matched field as the target topic name.</p>
         */
        @NameInMap("DynamicTopic")
        public CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic dynamicTopic;

        /**
         * <p>The message headers.</p>
         */
        @NameInMap("Headers")
        public CreateEventStreamingRequestSinkSinkKafkaParametersHeaders headers;

        /**
         * <p>The target service type is ApsaraMQ for Kafka.</p>
         */
        @NameInMap("InstanceId")
        public CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId instanceId;

        /**
         * <p>The message key.</p>
         */
        @NameInMap("Key")
        public CreateEventStreamingRequestSinkSinkKafkaParametersKey key;

        /**
         * <p>The topic name.</p>
         */
        @NameInMap("Topic")
        public CreateEventStreamingRequestSinkSinkKafkaParametersTopic topic;

        /**
         * <p>The message body.</p>
         */
        @NameInMap("Value")
        public CreateEventStreamingRequestSinkSinkKafkaParametersValue value;

        public static CreateEventStreamingRequestSinkSinkKafkaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkKafkaParameters self = new CreateEventStreamingRequestSinkSinkKafkaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setAcks(CreateEventStreamingRequestSinkSinkKafkaParametersAcks acks) {
            this.acks = acks;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersAcks getAcks() {
            return this.acks;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setCompressionType(String compressionType) {
            this.compressionType = compressionType;
            return this;
        }
        public String getCompressionType() {
            return this.compressionType;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setDynamicTopic(CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic dynamicTopic) {
            this.dynamicTopic = dynamicTopic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersDynamicTopic getDynamicTopic() {
            return this.dynamicTopic;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setHeaders(CreateEventStreamingRequestSinkSinkKafkaParametersHeaders headers) {
            this.headers = headers;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersHeaders getHeaders() {
            return this.headers;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setInstanceId(CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersInstanceId getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setKey(CreateEventStreamingRequestSinkSinkKafkaParametersKey key) {
            this.key = key;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersKey getKey() {
            return this.key;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setTopic(CreateEventStreamingRequestSinkSinkKafkaParametersTopic topic) {
            this.topic = topic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersTopic getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSinkSinkKafkaParameters setValue(CreateEventStreamingRequestSinkSinkKafkaParametersValue value) {
            this.value = value;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParametersValue getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkMNSParametersBody extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkMNSParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkMNSParametersBody self = new CreateEventStreamingRequestSinkSinkMNSParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode extends TeaModel {
        /**
         * <p>The event transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>Specifies whether to enable Base64 encoding.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode self = new CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkMNSParametersQueueName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the MNS queue.</p>
         * 
         * <strong>example:</strong>
         * <p>MyQueue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkMNSParametersQueueName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkMNSParametersQueueName self = new CreateEventStreamingRequestSinkSinkMNSParametersQueueName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersQueueName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersQueueName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkMNSParametersQueueName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkMNSParameters extends TeaModel {
        /**
         * <p>The message content.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkMNSParametersBody body;

        /**
         * <p>Specifies whether to enable Base64 encoding.</p>
         */
        @NameInMap("IsBase64Encode")
        public CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode isBase64Encode;

        /**
         * <p>The target service type is Message Service (MNS).</p>
         */
        @NameInMap("QueueName")
        public CreateEventStreamingRequestSinkSinkMNSParametersQueueName queueName;

        public static CreateEventStreamingRequestSinkSinkMNSParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkMNSParameters self = new CreateEventStreamingRequestSinkSinkMNSParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkMNSParameters setBody(CreateEventStreamingRequestSinkSinkMNSParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkMNSParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkMNSParameters setIsBase64Encode(CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode isBase64Encode) {
            this.isBase64Encode = isBase64Encode;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkMNSParametersIsBase64Encode getIsBase64Encode() {
            return this.isBase64Encode;
        }

        public CreateEventStreamingRequestSinkSinkMNSParameters setQueueName(CreateEventStreamingRequestSinkSinkMNSParametersQueueName queueName) {
            this.queueName = queueName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkMNSParametersQueueName getQueueName() {
            return this.queueName;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message content.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody self = new CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId self = new CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The filter properties.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties self = new CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The routing rule for messages. This parameter is required only when the TargetType parameter is set to Exchange.</p>
         * 
         * <strong>example:</strong>
         * <p>housekeeping</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey self = new CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters extends TeaModel {
        /**
         * <p>The authentication type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACL</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The message content.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody body;

        /**
         * <p>The endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Endpoint&quot;</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The exchange mode. This parameter is required only when the TargetType parameter is set to Exchange.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Exchange&quot;</p>
         */
        @NameInMap("Exchange")
        public String exchange;

        /**
         * <p>The message ID.</p>
         */
        @NameInMap("MessageId")
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId messageId;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The password of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The filter properties.</p>
         */
        @NameInMap("Properties")
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties properties;

        /**
         * <p>The queue name.</p>
         * 
         * <strong>example:</strong>
         * <p>queue_api_1642474203601</p>
         */
        @NameInMap("QueueName")
        public String queueName;

        /**
         * <p>The routing rule for messages. This parameter is required only when the TargetType parameter is set to Exchange.</p>
         */
        @NameInMap("RoutingKey")
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey routingKey;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The target type.</p>
         * 
         * <strong>example:</strong>
         * <p>Exchange</p>
         */
        @NameInMap("TargetType")
        public String targetType;

        /**
         * <p>The username of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Username")
        public String username;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The name of the vhost for the Message Queue for RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>eb-connect</p>
         */
        @NameInMap("VirtualHostName")
        public String virtualHostName;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters self = new CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setBody(CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setExchange(String exchange) {
            this.exchange = exchange;
            return this;
        }
        public String getExchange() {
            return this.exchange;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setMessageId(CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId messageId) {
            this.messageId = messageId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersMessageId getMessageId() {
            return this.messageId;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setProperties(CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties properties) {
            this.properties = properties;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersProperties getProperties() {
            return this.properties;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setQueueName(String queueName) {
            this.queueName = queueName;
            return this;
        }
        public String getQueueName() {
            return this.queueName;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setRoutingKey(CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey routingKey) {
            this.routingKey = routingKey;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParametersRoutingKey getRoutingKey() {
            return this.routingKey;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setTargetType(String targetType) {
            this.targetType = targetType;
            return this;
        }
        public String getTargetType() {
            return this.targetType;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setVirtualHostName(String virtualHostName) {
            this.virtualHostName = virtualHostName;
            return this;
        }
        public String getVirtualHostName() {
            return this.virtualHostName;
        }

        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The authentication method.</p>
         * 
         * <strong>example:</strong>
         * <p>BASIC_AUTH</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType self = new CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersData extends TeaModel {
        /**
         * <p>The transformation format. Default value: JSONPATH.</p>
         * 
         * <strong>example:</strong>
         * <p>JSAONPATH</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The metric content.</p>
         * 
         * <strong>example:</strong>
         * <p>$.data</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersData build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersData self = new CreateEventStreamingRequestSinkSinkPrometheusParametersData();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersData setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersData setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersData setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The HTTP request header template style. Specify this parameter when Form is set to TEMPLATE. The result of the event content transformation must be in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;user_name&quot;:&quot;${name}&quot;
         * }</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <ul>
         * <li>CONSTANT: the constant value.</li>
         * <li>JSONPATH: the content extracted by using JSONPath.</li>
         * <li>TEMPLATE: the template variable.</li>
         * </ul>
         * <p>Note: The Value field cannot exceed 10,240 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters self = new CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType self = new CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersPassword extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>yourPassword</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersPassword build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersPassword self = new CreateEventStreamingRequestSinkSinkPrometheusParametersPassword();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersPassword setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersPassword setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersPassword setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-mw43*****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId self = new CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId extends TeaModel {
        /**
         * <p>The generation method of the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: a constant.</li>
         * <li>JSONPATH: a value extracted from the event content.</li>
         * <li>TEMPLATE: a template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. Specify this parameter when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsCaCertId}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the ID of the CA certificate in CAS.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567-cn-hangzhou</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId self = new CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId extends TeaModel {
        /**
         * <p>The generation method of the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: a constant.</li>
         * <li>JSONPATH: a value extracted from the event content.</li>
         * <li>TEMPLATE: a template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. Specify this parameter when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsClientCertId}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the ID of the client certificate in CAS.</p>
         * 
         * <strong>example:</strong>
         * <p>7654321-cn-hangzhou</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId self = new CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled extends TeaModel {
        /**
         * <p>The generation method of the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: a constant.</li>
         * <li>JSONPATH: a value extracted from the event content.</li>
         * <li>TEMPLATE: a template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. Specify this parameter when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsEnabled}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify whether to enable TLS. Valid values:</p>
         * <ul>
         * <li>true: enables TLS.</li>
         * <li>false: disables TLS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled self = new CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols extends TeaModel {
        /**
         * <p>The generation method of the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: a constant.</li>
         * <li>JSONPATH: a value extracted from the event content.</li>
         * <li>TEMPLATE: a template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. Specify this parameter when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsProtocols}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the allowed TLS protocol versions, separated by commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>TLSv1.2,TLSv1.3</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols self = new CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName extends TeaModel {
        /**
         * <p>The generation method of the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: a constant.</li>
         * <li>JSONPATH: a value extracted from the event content.</li>
         * <li>TEMPLATE: a template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. Specify this parameter when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsRoleName}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify the RAM role name.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunEventBridgeAccessingCASRole</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName self = new CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname extends TeaModel {
        /**
         * <p>The generation method of the parameter value. Valid values:</p>
         * <ul>
         * <li>CONSTANT: a constant.</li>
         * <li>JSONPATH: a value extracted from the event content.</li>
         * <li>TEMPLATE: a template.
         * Default value: CONSTANT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template content. Specify this parameter when Form is set to TEMPLATE.</p>
         * 
         * <strong>example:</strong>
         * <p>${tlsVerifyHostname}</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The parameter value. Specify whether to verify the hostname in the server certificate. Valid values: true and false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname self = new CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersURL extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style. Leave this parameter empty when Form is set to CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The Prometheus Remote Write URL.</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersURL build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersURL self = new CreateEventStreamingRequestSinkSinkPrometheusParametersURL();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersURL setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersURL setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersURL setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersUsername extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>****admin</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersUsername build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersUsername self = new CreateEventStreamingRequestSinkSinkPrometheusParametersUsername();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersUsername setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersUsername setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersUsername setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The vSwitch IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-dwaafds****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId self = new CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-2ze7u5i17mbqtx1p****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId self = new CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkPrometheusParameters extends TeaModel {
        /**
         * <p>The authentication method.</p>
         */
        @NameInMap("AuthorizationType")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType authorizationType;

        /**
         * <p>The metric content.</p>
         */
        @NameInMap("Data")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersData data;

        /**
         * <p>The data structure of the request header parameters.</p>
         */
        @NameInMap("HeaderParameters")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters headerParameters;

        /**
         * <p>The network type.</p>
         */
        @NameInMap("NetworkType")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType networkType;

        /**
         * <p>The password.</p>
         */
        @NameInMap("Password")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersPassword password;

        /**
         * <p>The security group ID.</p>
         */
        @NameInMap("SecurityGroupId")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId securityGroupId;

        /**
         * <p>[Required when TLS is enabled] The CA trust certificate ID, which is the ID of the CA certificate uploaded in Certificate Management Service (CAS). It is used to verify the validity of the Prometheus server certificate and prevent man-in-the-middle attacks.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;1234567-cn-hangzhou&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        @NameInMap("TlsCaCertId")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId tlsCaCertId;

        /**
         * <p>[Required for mutual authentication] The client certificate ID, which is the ID of the client certificate uploaded in CAS. After you configure this parameter, mutual TLS (mTLS) authentication is enabled, and the Prometheus server verifies the client identity.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;7654321-cn-hangzhou&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        @NameInMap("TlsClientCertId")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId tlsClientCertId;

        /**
         * <p>Specifies whether to enable custom TLS configuration. Valid values:</p>
         * <ul>
         * <li>true: enables custom TLS configuration.</li>
         * <li>false: disables custom TLS configuration.
         * After you enable this feature, you can configure one-way or mutual TLS (mTLS) authentication by using TlsCaCertId and TlsClientCertId.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;true&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        @NameInMap("TlsEnabled")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled tlsEnabled;

        /**
         * <p>The allowed TLS TLS versions. Separate multiple versions with commas (,). If you do not specify this parameter, the default server TLS versions are used.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;TLSv1.2,TLSv1.3&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        @NameInMap("TlsProtocols")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols tlsProtocols;

        /**
         * <p>The RAM role name. This role grants authorization to the event bus EventBridge to read the certificate content in CAS. You must create a role in the Resource Access Management (RAM) console and set the trusted service to the event bus in Settings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;AliyunEventBridgeAccessingCASRole&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        @NameInMap("TlsRoleName")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName tlsRoleName;

        /**
         * <p>Specifies whether to verify the hostname in the server certificate. Valid values: true (verify) and false (do not verify). Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;true&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        @NameInMap("TlsVerifyHostname")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname tlsVerifyHostname;

        /**
         * <p>The Prometheus Remote Write URL.</p>
         */
        @NameInMap("URL")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersURL URL;

        /**
         * <p>The username.</p>
         */
        @NameInMap("Username")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersUsername username;

        /**
         * <p>The vSwitch IDs.</p>
         */
        @NameInMap("VSwitchId")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId vSwitchId;

        /**
         * <p>The VPC ID.</p>
         */
        @NameInMap("VpcId")
        public CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId vpcId;

        public static CreateEventStreamingRequestSinkSinkPrometheusParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkPrometheusParameters self = new CreateEventStreamingRequestSinkSinkPrometheusParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setAuthorizationType(CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType authorizationType) {
            this.authorizationType = authorizationType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersAuthorizationType getAuthorizationType() {
            return this.authorizationType;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setData(CreateEventStreamingRequestSinkSinkPrometheusParametersData data) {
            this.data = data;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersData getData() {
            return this.data;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setHeaderParameters(CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters headerParameters) {
            this.headerParameters = headerParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersHeaderParameters getHeaderParameters() {
            return this.headerParameters;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setNetworkType(CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType networkType) {
            this.networkType = networkType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersNetworkType getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setPassword(CreateEventStreamingRequestSinkSinkPrometheusParametersPassword password) {
            this.password = password;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersPassword getPassword() {
            return this.password;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setSecurityGroupId(CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersSecurityGroupId getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setTlsCaCertId(CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId tlsCaCertId) {
            this.tlsCaCertId = tlsCaCertId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsCaCertId getTlsCaCertId() {
            return this.tlsCaCertId;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setTlsClientCertId(CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId tlsClientCertId) {
            this.tlsClientCertId = tlsClientCertId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsClientCertId getTlsClientCertId() {
            return this.tlsClientCertId;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setTlsEnabled(CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled tlsEnabled) {
            this.tlsEnabled = tlsEnabled;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsEnabled getTlsEnabled() {
            return this.tlsEnabled;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setTlsProtocols(CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols tlsProtocols) {
            this.tlsProtocols = tlsProtocols;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsProtocols getTlsProtocols() {
            return this.tlsProtocols;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setTlsRoleName(CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName tlsRoleName) {
            this.tlsRoleName = tlsRoleName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsRoleName getTlsRoleName() {
            return this.tlsRoleName;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setTlsVerifyHostname(CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname tlsVerifyHostname) {
            this.tlsVerifyHostname = tlsVerifyHostname;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersTlsVerifyHostname getTlsVerifyHostname() {
            return this.tlsVerifyHostname;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setURL(CreateEventStreamingRequestSinkSinkPrometheusParametersURL URL) {
            this.URL = URL;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersURL getURL() {
            return this.URL;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setUsername(CreateEventStreamingRequestSinkSinkPrometheusParametersUsername username) {
            this.username = username;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersUsername getUsername() {
            return this.username;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setVSwitchId(CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersVSwitchId getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateEventStreamingRequestSinkSinkPrometheusParameters setVpcId(CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParametersVpcId getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersBody extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersBody self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the exchange in the ApsaraMQ for RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>a_exchange</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The instance ID of the ApsaraMQ for RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>a5ff91ad4f3f24947887fe184fc2****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the queue in the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MyQueue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The routing rule for messages.</p>
         * 
         * <strong>example:</strong>
         * <p>housekeeping</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-mw43*****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The target type. Valid values:</p>
         * <ul>
         * <li>Exchange: Exchange mode.</li>
         * <li>Queue: Queue mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Exchange/Queue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vbr-8vb835n3zf9shwl****mp</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The name of the vhost in the ApsaraMQ for RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rabbit-host</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-2ze7u5i17mbqtx1p****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId self = new CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRabbitMQParameters extends TeaModel {
        /**
         * <p>The message content.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersBody body;

        /**
         * <p>The exchange mode. This parameter is required only when the TargetType parameter is set to Exchange.</p>
         */
        @NameInMap("Exchange")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange exchange;

        /**
         * <p>The target service type is ApsaraMQ for RabbitMQ.</p>
         */
        @NameInMap("InstanceId")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId instanceId;

        /**
         * <p>The message ID.</p>
         */
        @NameInMap("MessageId")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId messageId;

        /**
         * <p>The network type.</p>
         */
        @NameInMap("NetworkType")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType networkType;

        /**
         * <p>The filter properties.</p>
         */
        @NameInMap("Properties")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties properties;

        /**
         * <p>The queue mode. This parameter is required only when the TargetType parameter is set to Queue.</p>
         */
        @NameInMap("QueueName")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName queueName;

        /**
         * <p>The routing rule for messages. This parameter is required only when the TargetType parameter is set to Exchange.</p>
         */
        @NameInMap("RoutingKey")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey routingKey;

        /**
         * <p>The security group ID.</p>
         */
        @NameInMap("SecurityGroupId")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId securityGroupId;

        /**
         * <p>The target type.</p>
         */
        @NameInMap("TargetType")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType targetType;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         */
        @NameInMap("VSwitchIds")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds vSwitchIds;

        /**
         * <p>The name of the vhost in the ApsaraMQ for RabbitMQ instance.</p>
         */
        @NameInMap("VirtualHostName")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName virtualHostName;

        /**
         * <p>The VPC ID.</p>
         */
        @NameInMap("VpcId")
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId vpcId;

        public static CreateEventStreamingRequestSinkSinkRabbitMQParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRabbitMQParameters self = new CreateEventStreamingRequestSinkSinkRabbitMQParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setBody(CreateEventStreamingRequestSinkSinkRabbitMQParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setExchange(CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange exchange) {
            this.exchange = exchange;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersExchange getExchange() {
            return this.exchange;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setInstanceId(CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersInstanceId getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setMessageId(CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId messageId) {
            this.messageId = messageId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersMessageId getMessageId() {
            return this.messageId;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setNetworkType(CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType networkType) {
            this.networkType = networkType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersNetworkType getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setProperties(CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties properties) {
            this.properties = properties;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersProperties getProperties() {
            return this.properties;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setQueueName(CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName queueName) {
            this.queueName = queueName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersQueueName getQueueName() {
            return this.queueName;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setRoutingKey(CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey routingKey) {
            this.routingKey = routingKey;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersRoutingKey getRoutingKey() {
            return this.routingKey;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setSecurityGroupId(CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersSecurityGroupId getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setTargetType(CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType targetType) {
            this.targetType = targetType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersTargetType getTargetType() {
            return this.targetType;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setVSwitchIds(CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVSwitchIds getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setVirtualHostName(CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName virtualHostName) {
            this.virtualHostName = virtualHostName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVirtualHostName getVirtualHostName() {
            return this.virtualHostName;
        }

        public CreateEventStreamingRequestSinkSinkRabbitMQParameters setVpcId(CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParametersVpcId getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1670656652009</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp self = new CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Group&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup self = new CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The topic name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-topic</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic self = new CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters extends TeaModel {
        /**
         * <p>The timestamp of the consumption checkpoint.</p>
         */
        @NameInMap("ConsumeTimestamp")
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp consumeTimestamp;

        /**
         * <p>The consumer group.</p>
         */
        @NameInMap("Group")
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup group;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>r-8vb64581862c****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud_4</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The topic name.</p>
         */
        @NameInMap("Topic")
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic topic;

        public static CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters self = new CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters setConsumeTimestamp(CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp consumeTimestamp) {
            this.consumeTimestamp = consumeTimestamp;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersConsumeTimestamp getConsumeTimestamp() {
            return this.consumeTimestamp;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters setGroup(CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup group) {
            this.group = group;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersGroup getGroup() {
            return this.group;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters setTopic(CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic topic) {
            this.topic = topic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParametersTopic getTopic() {
            return this.topic;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersBody extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersBody self = new CreateEventStreamingRequestSinkSinkRocketMQParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The delivery order type.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;DeliveryOrderType&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType self = new CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The endpoint of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vbr-8vbsvkkbpf3vb0zef****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint self = new CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The instance ID of the MSMQ for RocketMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MQ_INST_164901546557****_BAAN****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId self = new CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The password of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword self = new CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The instance type. Valid values:</p>
         * <ul>
         * <li>Cloud_4: Alibaba Cloud RocketMQ 4.0 instance (default).</li>
         * <li>Cloud_5: Alibaba Cloud RocketMQ 5.0 instance.</li>
         * <li>SelfBuilt: Self-managed Apache RocketMQ cluster.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Cloud_4</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType self = new CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The username of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername self = new CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersKeys extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersKeys build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersKeys self = new CreateEventStreamingRequestSinkSinkRocketMQParametersKeys();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersKeys setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersKeys setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersKeys setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The network type. Valid values:          </p>
         * <ul>
         * <li>PublicNetwork</li>
         * <li>PrivateNetwork</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PublicNetwork</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork self = new CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersProperties extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersProperties build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersProperties self = new CreateEventStreamingRequestSinkSinkRocketMQParametersProperties();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersProperties setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersProperties setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersProperties setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>b4bf375515f6440f942e3a20c33d****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId self = new CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The sharding key.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;ShardingKey&quot;</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey self = new CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersTags extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersTags build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersTags self = new CreateEventStreamingRequestSinkSinkRocketMQParametersTags();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersTags setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersTags setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersTopic extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The topic name of the MSMQ for RocketMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Mytopic</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersTopic self = new CreateEventStreamingRequestSinkSinkRocketMQParametersTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The vSwitch IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>vbr-8vb835n3zf9shwl****mp</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds self = new CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId extends TeaModel {
        /**
         * <p>The event transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vbr-8vb835n3zf9shwlvb****</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId self = new CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkRocketMQParameters extends TeaModel {
        /**
         * <p>The message content.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersBody body;

        /**
         * <p>The delivery order type.</p>
         */
        @NameInMap("DeliveryOrderType")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType deliveryOrderType;

        /**
         * <p>The endpoint of the instance.</p>
         */
        @NameInMap("InstanceEndpoint")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint instanceEndpoint;

        /**
         * <p>The target service type is MSMQ for RocketMQ.</p>
         */
        @NameInMap("InstanceId")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId instanceId;

        /**
         * <p>The password of the instance.</p>
         */
        @NameInMap("InstancePassword")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword instancePassword;

        /**
         * <p>The instance type.</p>
         */
        @NameInMap("InstanceType")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType instanceType;

        /**
         * <p>The username of the instance.</p>
         */
        @NameInMap("InstanceUsername")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername instanceUsername;

        /**
         * <p>The filter properties.</p>
         */
        @NameInMap("Keys")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersKeys keys;

        /**
         * <p>The network type. Valid values:</p>
         * <ul>
         * <li>PublicNetwork</li>
         * <li>PrivateNetwork</li>
         * </ul>
         */
        @NameInMap("Network")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork network;

        /**
         * <p>The filter properties.</p>
         */
        @NameInMap("Properties")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersProperties properties;

        /**
         * <p>The security group ID.</p>
         */
        @NameInMap("SecurityGroupId")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId securityGroupId;

        /**
         * <p>The sharding key.</p>
         */
        @NameInMap("ShardingKey")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey shardingKey;

        /**
         * <p>The filter properties.</p>
         */
        @NameInMap("Tags")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersTags tags;

        /**
         * <p>The topic of the MSMQ for RocketMQ instance.</p>
         */
        @NameInMap("Topic")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersTopic topic;

        /**
         * <p>The vSwitch IDs.</p>
         */
        @NameInMap("VSwitchIds")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds vSwitchIds;

        /**
         * <p>The VPC ID.</p>
         */
        @NameInMap("VpcId")
        public CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId vpcId;

        public static CreateEventStreamingRequestSinkSinkRocketMQParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkRocketMQParameters self = new CreateEventStreamingRequestSinkSinkRocketMQParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setBody(CreateEventStreamingRequestSinkSinkRocketMQParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setDeliveryOrderType(CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType deliveryOrderType) {
            this.deliveryOrderType = deliveryOrderType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersDeliveryOrderType getDeliveryOrderType() {
            return this.deliveryOrderType;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setInstanceEndpoint(CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint instanceEndpoint) {
            this.instanceEndpoint = instanceEndpoint;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceEndpoint getInstanceEndpoint() {
            return this.instanceEndpoint;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setInstanceId(CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceId getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setInstancePassword(CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword instancePassword) {
            this.instancePassword = instancePassword;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstancePassword getInstancePassword() {
            return this.instancePassword;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setInstanceType(CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceType getInstanceType() {
            return this.instanceType;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setInstanceUsername(CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername instanceUsername) {
            this.instanceUsername = instanceUsername;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersInstanceUsername getInstanceUsername() {
            return this.instanceUsername;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setKeys(CreateEventStreamingRequestSinkSinkRocketMQParametersKeys keys) {
            this.keys = keys;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersKeys getKeys() {
            return this.keys;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setNetwork(CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork network) {
            this.network = network;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersNetwork getNetwork() {
            return this.network;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setProperties(CreateEventStreamingRequestSinkSinkRocketMQParametersProperties properties) {
            this.properties = properties;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersProperties getProperties() {
            return this.properties;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setSecurityGroupId(CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersSecurityGroupId getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setShardingKey(CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey shardingKey) {
            this.shardingKey = shardingKey;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersShardingKey getShardingKey() {
            return this.shardingKey;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setTags(CreateEventStreamingRequestSinkSinkRocketMQParametersTags tags) {
            this.tags = tags;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersTags getTags() {
            return this.tags;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setTopic(CreateEventStreamingRequestSinkSinkRocketMQParametersTopic topic) {
            this.topic = topic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersTopic getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setVSwitchIds(CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersVSwitchIds getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSinkSinkRocketMQParameters setVpcId(CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParametersVpcId getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersBody extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>TEMPLATE</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>The value of ${key} is ${value}!</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;key&quot;: &quot;value&quot;
         * }</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersBody build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersBody self = new CreateEventStreamingRequestSinkSinkSLSParametersBody();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersBody setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersBody setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersBody setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersContentSchema extends TeaModel {
        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Key_1&quot;:{&quot;form&quot;:&quot;CONSTANT&quot;,&quot;value&quot;:&quot;demoKey&quot;},&quot;Value_1&quot;:{&quot;form&quot;:&quot;JSONPATH&quot;,&quot;value&quot;:&quot;$.data.value&quot;}}</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersContentSchema build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersContentSchema self = new CreateEventStreamingRequestSinkSinkSLSParametersContentSchema();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersContentSchema setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersContentSchema setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersContentSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersContentType extends TeaModel {
        /**
         * <p>The transformation format.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The value before transformation.</p>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersContentType build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersContentType self = new CreateEventStreamingRequestSinkSinkSLSParametersContentType();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersContentType setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersContentType setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersContentType setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersLogStore extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The Simple Log Service Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersLogStore build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersLogStore self = new CreateEventStreamingRequestSinkSinkSLSParametersLogStore();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersLogStore setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersLogStore setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersLogStore setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersProject extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The Simple Log Service project.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersProject build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersProject self = new CreateEventStreamingRequestSinkSinkSLSParametersProject();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersProject setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersProject setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersProject setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersRoleName extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>When granting authorization to the event bus EventBridge to use this role to read Simple Log Service logs, the following conditions must be met: When you create the role in the Resource Access Management (RAM) console, you must select Alibaba Cloud Service as the trusted entity and event bus as the trusted service.</p>
         * 
         * <strong>example:</strong>
         * <p>testRole</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersRoleName build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersRoleName self = new CreateEventStreamingRequestSinkSinkSLSParametersRoleName();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersRoleName setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersRoleName setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersRoleName setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParametersTopic extends TeaModel {
        /**
         * <p>The transformation format. Default value: CONSTANT.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("Form")
        public String form;

        /**
         * <p>The template style.</p>
         * 
         * <strong>example:</strong>
         * <p>Template string (if any)</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The topic to which the logs belong, which corresponds to the <strong>topic</strong> reserved field in Simple Log Service.</p>
         * 
         * <strong>example:</strong>
         * <p>testTopic</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestSinkSinkSLSParametersTopic build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParametersTopic self = new CreateEventStreamingRequestSinkSinkSLSParametersTopic();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersTopic setForm(String form) {
            this.form = form;
            return this;
        }
        public String getForm() {
            return this.form;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersTopic setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public CreateEventStreamingRequestSinkSinkSLSParametersTopic setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestSinkSinkSLSParameters extends TeaModel {
        /**
         * <p>The content sent to Simple Log Service.</p>
         */
        @NameInMap("Body")
        public CreateEventStreamingRequestSinkSinkSLSParametersBody body;

        /**
         * <p>The key-value pairs of custom logs. This parameter takes effect only when ContentType is set to KeyValue. Each key-value pair is represented by Key_n and Value_n.</p>
         */
        @NameInMap("ContentSchema")
        public CreateEventStreamingRequestSinkSinkSLSParametersContentSchema contentSchema;

        /**
         * <p>The data format in Simple Log Service. You can select the default format or configure specific key-value pairs. Valid values:</p>
         * <ul>
         * <li>JSON</li>
         * <li>KeyValue</li>
         * </ul>
         */
        @NameInMap("ContentType")
        public CreateEventStreamingRequestSinkSinkSLSParametersContentType contentType;

        /**
         * <p>The Simple Log Service Logstore.</p>
         */
        @NameInMap("LogStore")
        public CreateEventStreamingRequestSinkSinkSLSParametersLogStore logStore;

        /**
         * <p>The Simple Log Service project.</p>
         */
        @NameInMap("Project")
        public CreateEventStreamingRequestSinkSinkSLSParametersProject project;

        /**
         * <p>When granting authorization to the event bus EventBridge to use this role to read Simple Log Service logs, the following conditions must be met: When you create the role in the Resource Access Management (RAM) console, you must select Alibaba Cloud Service as the trusted entity and event bus as the trusted service.</p>
         */
        @NameInMap("RoleName")
        public CreateEventStreamingRequestSinkSinkSLSParametersRoleName roleName;

        /**
         * <p>The topic to which the logs belong, which corresponds to the <strong>topic</strong> reserved field in Simple Log Service.</p>
         */
        @NameInMap("Topic")
        public CreateEventStreamingRequestSinkSinkSLSParametersTopic topic;

        public static CreateEventStreamingRequestSinkSinkSLSParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSinkSinkSLSParameters self = new CreateEventStreamingRequestSinkSinkSLSParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setBody(CreateEventStreamingRequestSinkSinkSLSParametersBody body) {
            this.body = body;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersBody getBody() {
            return this.body;
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setContentSchema(CreateEventStreamingRequestSinkSinkSLSParametersContentSchema contentSchema) {
            this.contentSchema = contentSchema;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersContentSchema getContentSchema() {
            return this.contentSchema;
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setContentType(CreateEventStreamingRequestSinkSinkSLSParametersContentType contentType) {
            this.contentType = contentType;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersContentType getContentType() {
            return this.contentType;
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setLogStore(CreateEventStreamingRequestSinkSinkSLSParametersLogStore logStore) {
            this.logStore = logStore;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersLogStore getLogStore() {
            return this.logStore;
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setProject(CreateEventStreamingRequestSinkSinkSLSParametersProject project) {
            this.project = project;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersProject getProject() {
            return this.project;
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setRoleName(CreateEventStreamingRequestSinkSinkSLSParametersRoleName roleName) {
            this.roleName = roleName;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersRoleName getRoleName() {
            return this.roleName;
        }

        public CreateEventStreamingRequestSinkSinkSLSParameters setTopic(CreateEventStreamingRequestSinkSinkSLSParametersTopic topic) {
            this.topic = topic;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParametersTopic getTopic() {
            return this.topic;
        }

    }

    public static class CreateEventStreamingRequestSink extends TeaModel {
        /**
         * <p>The destination configuration for the AgentCore knowledge base. You must specify WorkspaceId, KnowledgeBaseId, and RoleName. RoleName is the name of the RAM role used to obtain temporary credentials for the user role.</p>
         */
        @NameInMap("SinkAgentCoreKnowledgeBaseParameters")
        public SinkAgentCoreKnowledgeBaseParameters sinkAgentCoreKnowledgeBaseParameters;

        /**
         * <p>The destination parameters for delivering event streams to an AgentMQ knowledge base. When you select this destination, you must also provide Catalog, Namespace, KnowledgeBaseName, KnowledgeBaseId, and RoleName.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Catalog&quot;:&quot;my_catalog&quot;,&quot;Namespace&quot;:&quot;my_namespace&quot;,&quot;KnowledgeBaseName&quot;:&quot;my-knowledge-base&quot;,&quot;KnowledgeBaseId&quot;:&quot;kb-0123456789abcdef&quot;,&quot;RoleName&quot;:&quot;EventBridgeInvokeAgentMQRole&quot;}</p>
         */
        @NameInMap("SinkAgentMQKnowledgeBaseParameters")
        public SinkAgentMQKnowledgeBaseParameters sinkAgentMQKnowledgeBaseParameters;

        /**
         * <p>The delivery parameters for the agent runtime.</p>
         */
        @NameInMap("SinkAgentRunParameters")
        public SinkAgentRunParameters sinkAgentRunParameters;

        /**
         * <p>The description.</p>
         */
        @NameInMap("SinkApacheKafkaParameters")
        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters sinkApacheKafkaParameters;

        /**
         * <p>The event source type.</p>
         */
        @NameInMap("SinkApacheRocketMQCheckpointParameters")
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters sinkApacheRocketMQCheckpointParameters;

        /**
         * <p>The delivery parameters for the API destination.</p>
         */
        @NameInMap("SinkApiDestinationParameters")
        public SinkApiDestinationParameters sinkApiDestinationParameters;

        /**
         * <p>The delivery parameters for Model Studio.</p>
         */
        @NameInMap("SinkBaiLianParameters")
        public SinkBaiLianParameters sinkBaiLianParameters;

        /**
         * <p>The Kafka sink connector parameters.</p>
         */
        @NameInMap("SinkCustomizedKafkaConnectorParameters")
        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters sinkCustomizedKafkaConnectorParameters;

        /**
         * <p>The Kafka sink parameters.</p>
         */
        @NameInMap("SinkCustomizedKafkaParameters")
        public CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters sinkCustomizedKafkaParameters;

        /**
         * <p>The DashVector sink parameters.</p>
         */
        @NameInMap("SinkDashVectorParameters")
        public CreateEventStreamingRequestSinkSinkDashVectorParameters sinkDashVectorParameters;

        /**
         * <p>The DataHub sink parameters.</p>
         */
        @NameInMap("SinkDataHubParameters")
        public CreateEventStreamingRequestSinkSinkDataHubParameters sinkDataHubParameters;

        /**
         * <p>The delivery parameters for the DataWorks trigger.</p>
         */
        @NameInMap("SinkDataWorksTriggerParameters")
        public SinkDataWorksTriggerParameters sinkDataWorksTriggerParameters;

        /**
         * <p>The event source type.</p>
         */
        @NameInMap("SinkDorisParameters")
        public CreateEventStreamingRequestSinkSinkDorisParameters sinkDorisParameters;

        /**
         * <p>The event target name.</p>
         */
        @NameInMap("SinkEventHouseParameters")
        public CreateEventStreamingRequestSinkSinkEventHouseParameters sinkEventHouseParameters;

        /**
         * <p>The function target.</p>
         */
        @NameInMap("SinkFcParameters")
        public CreateEventStreamingRequestSinkSinkFcParameters sinkFcParameters;

        /**
         * <p>The FnF sink parameters.</p>
         */
        @NameInMap("SinkFnfParameters")
        public CreateEventStreamingRequestSinkSinkFnfParameters sinkFnfParameters;

        /**
         * <p>The HTTPS delivery parameters.</p>
         */
        @NameInMap("SinkHttpsParameters")
        public SinkHttpsParameters sinkHttpsParameters;

        /**
         * <p>The sink Kafka parameters.</p>
         */
        @NameInMap("SinkKafkaParameters")
        public CreateEventStreamingRequestSinkSinkKafkaParameters sinkKafkaParameters;

        /**
         * <p>The knowledge base delivery parameters.</p>
         */
        @NameInMap("SinkKnowledgeBaseParameters")
        public SinkKnowledgeBaseParameters sinkKnowledgeBaseParameters;

        /**
         * <p>The destination parameters for delivering event streams to a Lingque knowledge base. Specify this parameter only when the sink type is Lingque knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AgentKey&quot;:&quot;xxxxxxxxxxxxxxxx&quot;,&quot;CategoryId&quot;:1234567,&quot;RoleName&quot;:&quot;AliyunEventBridgeDefaultRole&quot;}</p>
         */
        @NameInMap("SinkLingqueKnowledgeBaseParameters")
        public SinkLingqueKnowledgeBaseParameters sinkLingqueKnowledgeBaseParameters;

        /**
         * <p>The Message Service (MNS) event target.</p>
         */
        @NameInMap("SinkMNSParameters")
        public CreateEventStreamingRequestSinkSinkMNSParameters sinkMNSParameters;

        /**
         * <p>The MQTT delivery parameters.</p>
         */
        @NameInMap("SinkMQTTParameters")
        public SinkMQTTParameters sinkMQTTParameters;

        /**
         * <p>The delivery parameters for Object Storage Service (OSS).</p>
         */
        @NameInMap("SinkOSSParameters")
        public SinkOSSParameters sinkOSSParameters;

        /**
         * <p>The parameters for the self-managed RabbitMQ sink.</p>
         */
        @NameInMap("SinkOpenSourceRabbitMQParameters")
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters sinkOpenSourceRabbitMQParameters;

        /**
         * <p>The Prometheus sink parameters.</p>
         */
        @NameInMap("SinkPrometheusParameters")
        public CreateEventStreamingRequestSinkSinkPrometheusParameters sinkPrometheusParameters;

        /**
         * <p>The metadata delivery parameters for Message Queue for RabbitMQ.</p>
         */
        @NameInMap("SinkRabbitMQMetaParameters")
        public SinkRabbitMQMetaParameters sinkRabbitMQMetaParameters;

        /**
         * <p>The message synchronization delivery parameters for Message Queue for RabbitMQ.</p>
         */
        @NameInMap("SinkRabbitMQMsgSyncParameters")
        public SinkRabbitMQMsgSyncParameters sinkRabbitMQMsgSyncParameters;

        /**
         * <p>The parameters of the ApsaraMQ for RabbitMQ sink.</p>
         */
        @NameInMap("SinkRabbitMQParameters")
        public CreateEventStreamingRequestSinkSinkRabbitMQParameters sinkRabbitMQParameters;

        /**
         * <p>The event source type.</p>
         */
        @NameInMap("SinkRocketMQCheckpointParameters")
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters sinkRocketMQCheckpointParameters;

        /**
         * <p>The MSMQ for RocketMQ sink parameters.</p>
         */
        @NameInMap("SinkRocketMQParameters")
        public CreateEventStreamingRequestSinkSinkRocketMQParameters sinkRocketMQParameters;

        /**
         * <p>The parameters for the Simple Log Service (SLS) target.</p>
         */
        @NameInMap("SinkSLSParameters")
        public CreateEventStreamingRequestSinkSinkSLSParameters sinkSLSParameters;

        public static CreateEventStreamingRequestSink build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSink self = new CreateEventStreamingRequestSink();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSink setSinkAgentCoreKnowledgeBaseParameters(SinkAgentCoreKnowledgeBaseParameters sinkAgentCoreKnowledgeBaseParameters) {
            this.sinkAgentCoreKnowledgeBaseParameters = sinkAgentCoreKnowledgeBaseParameters;
            return this;
        }
        public SinkAgentCoreKnowledgeBaseParameters getSinkAgentCoreKnowledgeBaseParameters() {
            return this.sinkAgentCoreKnowledgeBaseParameters;
        }

        public CreateEventStreamingRequestSink setSinkAgentMQKnowledgeBaseParameters(SinkAgentMQKnowledgeBaseParameters sinkAgentMQKnowledgeBaseParameters) {
            this.sinkAgentMQKnowledgeBaseParameters = sinkAgentMQKnowledgeBaseParameters;
            return this;
        }
        public SinkAgentMQKnowledgeBaseParameters getSinkAgentMQKnowledgeBaseParameters() {
            return this.sinkAgentMQKnowledgeBaseParameters;
        }

        public CreateEventStreamingRequestSink setSinkAgentRunParameters(SinkAgentRunParameters sinkAgentRunParameters) {
            this.sinkAgentRunParameters = sinkAgentRunParameters;
            return this;
        }
        public SinkAgentRunParameters getSinkAgentRunParameters() {
            return this.sinkAgentRunParameters;
        }

        public CreateEventStreamingRequestSink setSinkApacheKafkaParameters(CreateEventStreamingRequestSinkSinkApacheKafkaParameters sinkApacheKafkaParameters) {
            this.sinkApacheKafkaParameters = sinkApacheKafkaParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheKafkaParameters getSinkApacheKafkaParameters() {
            return this.sinkApacheKafkaParameters;
        }

        public CreateEventStreamingRequestSink setSinkApacheRocketMQCheckpointParameters(CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters sinkApacheRocketMQCheckpointParameters) {
            this.sinkApacheRocketMQCheckpointParameters = sinkApacheRocketMQCheckpointParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkApacheRocketMQCheckpointParameters getSinkApacheRocketMQCheckpointParameters() {
            return this.sinkApacheRocketMQCheckpointParameters;
        }

        public CreateEventStreamingRequestSink setSinkApiDestinationParameters(SinkApiDestinationParameters sinkApiDestinationParameters) {
            this.sinkApiDestinationParameters = sinkApiDestinationParameters;
            return this;
        }
        public SinkApiDestinationParameters getSinkApiDestinationParameters() {
            return this.sinkApiDestinationParameters;
        }

        public CreateEventStreamingRequestSink setSinkBaiLianParameters(SinkBaiLianParameters sinkBaiLianParameters) {
            this.sinkBaiLianParameters = sinkBaiLianParameters;
            return this;
        }
        public SinkBaiLianParameters getSinkBaiLianParameters() {
            return this.sinkBaiLianParameters;
        }

        public CreateEventStreamingRequestSink setSinkCustomizedKafkaConnectorParameters(CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters sinkCustomizedKafkaConnectorParameters) {
            this.sinkCustomizedKafkaConnectorParameters = sinkCustomizedKafkaConnectorParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkCustomizedKafkaConnectorParameters getSinkCustomizedKafkaConnectorParameters() {
            return this.sinkCustomizedKafkaConnectorParameters;
        }

        public CreateEventStreamingRequestSink setSinkCustomizedKafkaParameters(CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters sinkCustomizedKafkaParameters) {
            this.sinkCustomizedKafkaParameters = sinkCustomizedKafkaParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkCustomizedKafkaParameters getSinkCustomizedKafkaParameters() {
            return this.sinkCustomizedKafkaParameters;
        }

        public CreateEventStreamingRequestSink setSinkDashVectorParameters(CreateEventStreamingRequestSinkSinkDashVectorParameters sinkDashVectorParameters) {
            this.sinkDashVectorParameters = sinkDashVectorParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDashVectorParameters getSinkDashVectorParameters() {
            return this.sinkDashVectorParameters;
        }

        public CreateEventStreamingRequestSink setSinkDataHubParameters(CreateEventStreamingRequestSinkSinkDataHubParameters sinkDataHubParameters) {
            this.sinkDataHubParameters = sinkDataHubParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDataHubParameters getSinkDataHubParameters() {
            return this.sinkDataHubParameters;
        }

        public CreateEventStreamingRequestSink setSinkDataWorksTriggerParameters(SinkDataWorksTriggerParameters sinkDataWorksTriggerParameters) {
            this.sinkDataWorksTriggerParameters = sinkDataWorksTriggerParameters;
            return this;
        }
        public SinkDataWorksTriggerParameters getSinkDataWorksTriggerParameters() {
            return this.sinkDataWorksTriggerParameters;
        }

        public CreateEventStreamingRequestSink setSinkDorisParameters(CreateEventStreamingRequestSinkSinkDorisParameters sinkDorisParameters) {
            this.sinkDorisParameters = sinkDorisParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkDorisParameters getSinkDorisParameters() {
            return this.sinkDorisParameters;
        }

        public CreateEventStreamingRequestSink setSinkEventHouseParameters(CreateEventStreamingRequestSinkSinkEventHouseParameters sinkEventHouseParameters) {
            this.sinkEventHouseParameters = sinkEventHouseParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkEventHouseParameters getSinkEventHouseParameters() {
            return this.sinkEventHouseParameters;
        }

        public CreateEventStreamingRequestSink setSinkFcParameters(CreateEventStreamingRequestSinkSinkFcParameters sinkFcParameters) {
            this.sinkFcParameters = sinkFcParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFcParameters getSinkFcParameters() {
            return this.sinkFcParameters;
        }

        public CreateEventStreamingRequestSink setSinkFnfParameters(CreateEventStreamingRequestSinkSinkFnfParameters sinkFnfParameters) {
            this.sinkFnfParameters = sinkFnfParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkFnfParameters getSinkFnfParameters() {
            return this.sinkFnfParameters;
        }

        public CreateEventStreamingRequestSink setSinkHttpsParameters(SinkHttpsParameters sinkHttpsParameters) {
            this.sinkHttpsParameters = sinkHttpsParameters;
            return this;
        }
        public SinkHttpsParameters getSinkHttpsParameters() {
            return this.sinkHttpsParameters;
        }

        public CreateEventStreamingRequestSink setSinkKafkaParameters(CreateEventStreamingRequestSinkSinkKafkaParameters sinkKafkaParameters) {
            this.sinkKafkaParameters = sinkKafkaParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkKafkaParameters getSinkKafkaParameters() {
            return this.sinkKafkaParameters;
        }

        public CreateEventStreamingRequestSink setSinkKnowledgeBaseParameters(SinkKnowledgeBaseParameters sinkKnowledgeBaseParameters) {
            this.sinkKnowledgeBaseParameters = sinkKnowledgeBaseParameters;
            return this;
        }
        public SinkKnowledgeBaseParameters getSinkKnowledgeBaseParameters() {
            return this.sinkKnowledgeBaseParameters;
        }

        public CreateEventStreamingRequestSink setSinkLingqueKnowledgeBaseParameters(SinkLingqueKnowledgeBaseParameters sinkLingqueKnowledgeBaseParameters) {
            this.sinkLingqueKnowledgeBaseParameters = sinkLingqueKnowledgeBaseParameters;
            return this;
        }
        public SinkLingqueKnowledgeBaseParameters getSinkLingqueKnowledgeBaseParameters() {
            return this.sinkLingqueKnowledgeBaseParameters;
        }

        public CreateEventStreamingRequestSink setSinkMNSParameters(CreateEventStreamingRequestSinkSinkMNSParameters sinkMNSParameters) {
            this.sinkMNSParameters = sinkMNSParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkMNSParameters getSinkMNSParameters() {
            return this.sinkMNSParameters;
        }

        public CreateEventStreamingRequestSink setSinkMQTTParameters(SinkMQTTParameters sinkMQTTParameters) {
            this.sinkMQTTParameters = sinkMQTTParameters;
            return this;
        }
        public SinkMQTTParameters getSinkMQTTParameters() {
            return this.sinkMQTTParameters;
        }

        public CreateEventStreamingRequestSink setSinkOSSParameters(SinkOSSParameters sinkOSSParameters) {
            this.sinkOSSParameters = sinkOSSParameters;
            return this;
        }
        public SinkOSSParameters getSinkOSSParameters() {
            return this.sinkOSSParameters;
        }

        public CreateEventStreamingRequestSink setSinkOpenSourceRabbitMQParameters(CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters sinkOpenSourceRabbitMQParameters) {
            this.sinkOpenSourceRabbitMQParameters = sinkOpenSourceRabbitMQParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkOpenSourceRabbitMQParameters getSinkOpenSourceRabbitMQParameters() {
            return this.sinkOpenSourceRabbitMQParameters;
        }

        public CreateEventStreamingRequestSink setSinkPrometheusParameters(CreateEventStreamingRequestSinkSinkPrometheusParameters sinkPrometheusParameters) {
            this.sinkPrometheusParameters = sinkPrometheusParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkPrometheusParameters getSinkPrometheusParameters() {
            return this.sinkPrometheusParameters;
        }

        public CreateEventStreamingRequestSink setSinkRabbitMQMetaParameters(SinkRabbitMQMetaParameters sinkRabbitMQMetaParameters) {
            this.sinkRabbitMQMetaParameters = sinkRabbitMQMetaParameters;
            return this;
        }
        public SinkRabbitMQMetaParameters getSinkRabbitMQMetaParameters() {
            return this.sinkRabbitMQMetaParameters;
        }

        public CreateEventStreamingRequestSink setSinkRabbitMQMsgSyncParameters(SinkRabbitMQMsgSyncParameters sinkRabbitMQMsgSyncParameters) {
            this.sinkRabbitMQMsgSyncParameters = sinkRabbitMQMsgSyncParameters;
            return this;
        }
        public SinkRabbitMQMsgSyncParameters getSinkRabbitMQMsgSyncParameters() {
            return this.sinkRabbitMQMsgSyncParameters;
        }

        public CreateEventStreamingRequestSink setSinkRabbitMQParameters(CreateEventStreamingRequestSinkSinkRabbitMQParameters sinkRabbitMQParameters) {
            this.sinkRabbitMQParameters = sinkRabbitMQParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRabbitMQParameters getSinkRabbitMQParameters() {
            return this.sinkRabbitMQParameters;
        }

        public CreateEventStreamingRequestSink setSinkRocketMQCheckpointParameters(CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters sinkRocketMQCheckpointParameters) {
            this.sinkRocketMQCheckpointParameters = sinkRocketMQCheckpointParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQCheckpointParameters getSinkRocketMQCheckpointParameters() {
            return this.sinkRocketMQCheckpointParameters;
        }

        public CreateEventStreamingRequestSink setSinkRocketMQParameters(CreateEventStreamingRequestSinkSinkRocketMQParameters sinkRocketMQParameters) {
            this.sinkRocketMQParameters = sinkRocketMQParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkRocketMQParameters getSinkRocketMQParameters() {
            return this.sinkRocketMQParameters;
        }

        public CreateEventStreamingRequestSink setSinkSLSParameters(CreateEventStreamingRequestSinkSinkSLSParameters sinkSLSParameters) {
            this.sinkSLSParameters = sinkSLSParameters;
            return this;
        }
        public CreateEventStreamingRequestSinkSinkSLSParameters getSinkSLSParameters() {
            return this.sinkSLSParameters;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey extends TeaModel {
        /**
         * <p>[Required] The Alibaba Cloud Resource Name (ARN) of the KMS resource that stores the SSL private key. This ARN is used to locate the KMS instance that stores the client private key. Format example: &quot;acs:kms:cn-hangzhou:123456789:secret/ssl-keystore-key-xxxx&quot;. To obtain the ARN, view the ARN information of the corresponding key in the KMS console.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;KmsArn&quot;</p>
         */
        @NameInMap("KmsArn")
        public String kmsArn;

        /**
         * <p>[KMS KV mode] The key name in the KMS secret. When the secret stored in KMS uses a key-value pair (KV) structure, specify this parameter to indicate the key that corresponds to the SSL private key. Example: If the KMS secret is &quot;{&quot;ssl_keystore_key&quot;:&quot;-----BEGIN PRIVATE KEY-----...&quot;,&quot;ssl_truststore_key&quot;:&quot;...&quot;}&quot;, enter &quot;ssl_keystore_key&quot;. If the KMS secret uses the plaintext mode (directly storing the PEM content of the private key), leave this parameter empty.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;KmsSecretValueKey&quot;</p>
         */
        @NameInMap("KmsSecretValueKey")
        public String kmsSecretValueKey;

        public static CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey self = new CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey setKmsArn(String kmsArn) {
            this.kmsArn = kmsArn;
            return this;
        }
        public String getKmsArn() {
            return this.kmsArn;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey setKmsSecretValueKey(String kmsSecretValueKey) {
            this.kmsSecretValueKey = kmsSecretValueKey;
            return this;
        }
        public String getKmsSecretValueKey() {
            return this.kmsSecretValueKey;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceApacheKafkaParameters extends TeaModel {
        /**
         * <p>The endpoints.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Bootstraps&quot;</p>
         */
        @NameInMap("Bootstraps")
        public String bootstraps;

        /**
         * <p>The consumer group name.</p>
         * 
         * <strong>example:</strong>
         * <p>DEFAULT_GROUP</p>
         */
        @NameInMap("ConsumerGroup")
        public String consumerGroup;

        /**
         * <p>The network type of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The offset reset policy. Valid values:</p>
         * <ul>
         * <li>latest: The system reads data from the latest offset.</li>
         * <li>earliest: The system reads data from the earliest offset. This value is supported only when an unused consumer group is initialized for the first time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("OffsetReset")
        public String offsetReset;

        /**
         * <p>The SASL authentication mechanism of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SaslMechanism&quot;</p>
         */
        @NameInMap("SaslMechanism")
        public String saslMechanism;

        /**
         * <p>The SASL password of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>yourPassword</p>
         */
        @NameInMap("SaslPassword")
        public String saslPassword;

        /**
         * <p>The SASL username of Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SaslUser&quot;</p>
         */
        @NameInMap("SaslUser")
        public String saslUser;

        /**
         * <p>The security group ID of the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The security protocol type of Kafka. Valid values:</p>
         * <ul>
         * <li>SASL_SSL</li>
         * <li>PLAINTEXT</li>
         * <li>SASL_PLAINTEXT</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SASL_SSL</p>
         */
        @NameInMap("SecurityProtocol")
        public String securityProtocol;

        /**
         * <p>[Required for encrypted private keys] The password for the Kafka client private key. This password is required when the client private key is encrypted and protected by a password (that is, the PEM file contains the &quot;Proc-Type: 4,ENCRYPTED&quot; or &quot;ENCRYPTED&quot; marker). Leave this parameter empty if the private key is not encrypted. Note: This password is used only to decrypt the private key and is not related to Kafka authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>yourPassword</p>
         */
        @NameInMap("SslKeyPassword")
        public String sslKeyPassword;

        /**
         * <p>[Required for mutual authentication] The Kafka client certificate chain. This parameter is required when mutual SSL authentication (ssl.client.auth=required) is enabled on the Kafka server. Format requirements: Base64-encoded PEM format, including the client certificate and the complete certificate chain. The client certificate must be placed first, followed by intermediate CA certificates. The root CA certificate is optional. Note: Ensure that the content of each PEM file starts with &quot;-----BEGIN CERTIFICATE-----&quot; and ends with &quot;-----END CERTIFICATE-----&quot; before you concatenate and encode them in Base64.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SslKeystoreCertificateChain&quot;</p>
         */
        @NameInMap("SslKeystoreCertificateChain")
        public String sslKeystoreCertificateChain;

        /**
         * <p>[Required for bidirectional authentication] The SSL private key configuration object. When bidirectional SSL authentication is enabled on the Kafka server, you must provide the client private key. Only the KMS pattern is supported for keys. You can specify the Key Management Service (KMS) EPS resource that stores the private key by using KmsArn. The system retrieves the private key content from KMS only in memory, which provides higher security. Configuration example: {&quot;KmsArn&quot;: &quot;acs:kms:cn-hangzhou:123456789:secret/ssl-key-xxxx&quot;, &quot;KmsSecretValueKey&quot;: &quot;keystore_private_key&quot;}.</p>
         */
        @NameInMap("SslKeystoreKey")
        public CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey sslKeystoreKey;

        /**
         * <p>[Required for SSL scenarios] The trusted certificate for the Kafka server. This certificate is used to authenticate the validity of the SSL certificate of the Kafka broker and prevent man-in-the-middle attacks. Format requirements: Base64 encoding in PEM format, which typically includes the CA certificate of the Kafka server or the server certificate itself. Example: Encode the content of the CA certificate PEM file in Base64. Ensure that the content starts with &quot;-----BEGIN CERTIFICATE-----&quot; and ends with &quot;-----END CERTIFICATE-----&quot;. If Kafka uses a self-signed certificate, you must provide the CA certificate that issued the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;SslTruststoreCertificates&quot;</p>
         */
        @NameInMap("SslTruststoreCertificates")
        public String sslTruststoreCertificates;

        /**
         * <p>The topic name.</p>
         * 
         * <strong>example:</strong>
         * <p>LTC_CACHE_PRD</p>
         */
        @NameInMap("Topic")
        public String topic;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The data type. Valid values:</p>
         * <ul>
         * <li>Text</li>
         * <li>Binary</li>
         * <li>Json</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("ValueDataType")
        public String valueDataType;

        /**
         * <p>The VPC ID of the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceApacheKafkaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceApacheKafkaParameters self = new CreateEventStreamingRequestSourceSourceApacheKafkaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setBootstraps(String bootstraps) {
            this.bootstraps = bootstraps;
            return this;
        }
        public String getBootstraps() {
            return this.bootstraps;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setConsumerGroup(String consumerGroup) {
            this.consumerGroup = consumerGroup;
            return this;
        }
        public String getConsumerGroup() {
            return this.consumerGroup;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setOffsetReset(String offsetReset) {
            this.offsetReset = offsetReset;
            return this;
        }
        public String getOffsetReset() {
            return this.offsetReset;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSaslMechanism(String saslMechanism) {
            this.saslMechanism = saslMechanism;
            return this;
        }
        public String getSaslMechanism() {
            return this.saslMechanism;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSaslPassword(String saslPassword) {
            this.saslPassword = saslPassword;
            return this;
        }
        public String getSaslPassword() {
            return this.saslPassword;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSaslUser(String saslUser) {
            this.saslUser = saslUser;
            return this;
        }
        public String getSaslUser() {
            return this.saslUser;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSecurityProtocol(String securityProtocol) {
            this.securityProtocol = securityProtocol;
            return this;
        }
        public String getSecurityProtocol() {
            return this.securityProtocol;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSslKeyPassword(String sslKeyPassword) {
            this.sslKeyPassword = sslKeyPassword;
            return this;
        }
        public String getSslKeyPassword() {
            return this.sslKeyPassword;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSslKeystoreCertificateChain(String sslKeystoreCertificateChain) {
            this.sslKeystoreCertificateChain = sslKeystoreCertificateChain;
            return this;
        }
        public String getSslKeystoreCertificateChain() {
            return this.sslKeystoreCertificateChain;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSslKeystoreKey(CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey sslKeystoreKey) {
            this.sslKeystoreKey = sslKeystoreKey;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceApacheKafkaParametersSslKeystoreKey getSslKeystoreKey() {
            return this.sslKeystoreKey;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setSslTruststoreCertificates(String sslTruststoreCertificates) {
            this.sslTruststoreCertificates = sslTruststoreCertificates;
            return this;
        }
        public String getSslTruststoreCertificates() {
            return this.sslTruststoreCertificates;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setValueDataType(String valueDataType) {
            this.valueDataType = valueDataType;
            return this;
        }
        public String getValueDataType() {
            return this.valueDataType;
        }

        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters extends TeaModel {
        /**
         * <p>The endpoint of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>reg****-vpc.cn-zhangjiakou.aliyuncs.com</p>
         */
        @NameInMap("InstanceEndpoint")
        public String instanceEndpoint;

        /**
         * <p>The password of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("InstancePassword")
        public String instancePassword;

        /**
         * <p>The username of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("InstanceUsername")
        public String instanceUsername;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The message topic.</p>
         */
        @NameInMap("Topics")
        public java.util.List<String> topics;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;VSwitchId&quot;</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters self = new CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setInstanceEndpoint(String instanceEndpoint) {
            this.instanceEndpoint = instanceEndpoint;
            return this;
        }
        public String getInstanceEndpoint() {
            return this.instanceEndpoint;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setInstancePassword(String instancePassword) {
            this.instancePassword = instancePassword;
            return this;
        }
        public String getInstancePassword() {
            return this.instancePassword;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setInstanceUsername(String instanceUsername) {
            this.instanceUsername = instanceUsername;
            return this;
        }
        public String getInstanceUsername() {
            return this.instanceUsername;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setTopics(java.util.List<String> topics) {
            this.topics = topics;
            return this;
        }
        public java.util.List<String> getTopics() {
            return this.topics;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters extends TeaModel {
        /**
         * <p>The connector configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *           &quot;connector.class&quot;: &quot;com.mongodb.kafka.connect.MongoSinkConnector&quot;,
         *           &quot;tasks.max&quot;: &quot;1&quot;,
         *           &quot;topics&quot;: &quot;sourceA,sourceB&quot;
         *         }</p>
         */
        @NameInMap("Config")
        public java.util.Map<String, ?> config;

        /**
         * <p>The name of the connector.</p>
         * 
         * <strong>example:</strong>
         * <p>test-name</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters self = new CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters setConfig(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }
        public java.util.Map<String, ?> getConfig() {
            return this.config;
        }

        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters extends TeaModel {
        /**
         * <p>The download URL of the ZIP package in OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;<a href="https://examplebucket.oss-cn-hangzhou.aliyuncs.com/testDoc/Old_Homebrew/2024-06-26%2022%3A34%3A08/opt/homebrew/homebrew/Library/Homebrew/test/support/fixtures/cask/AppWithBinary.zip?OSSAccessKeyId=ri&Expires=1725539627&Signature=rb8q3OpV2i3gZJ">https://examplebucket.oss-cn-hangzhou.aliyuncs.com/testDoc/Old_Homebrew/2024-06-26%2022%3A34%3A08/opt/homebrew/homebrew/Library/Homebrew/test/support/fixtures/cask/AppWithBinary.zip?OSSAccessKeyId=ri&amp;Expires=1725539627&amp;Signature=rb8q3OpV2i3gZJ</a>&quot;</p>
         */
        @NameInMap("ConnectorPackageUrl")
        public String connectorPackageUrl;

        /**
         * <p>The connector parameters.</p>
         */
        @NameInMap("ConnectorParameters")
        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters connectorParameters;

        /**
         * <p>The Kafka instance configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         &quot;group.id&quot;: &quot;connect-eb-cluster-KAFKA_CONNECTORC&quot;,
         *         &quot;offset.storage.topic&quot;: &quot;connect-eb-offset-KAFKA_CONNECTOR_yjqC8K5ewC&quot;,
         *         &quot;config.storage.topic&quot;: &quot;connect-eb-config-KAFKA_CONNECTOR_yjqC8K5ewC&quot;,
         *         &quot;status.storage.topic&quot;: &quot;connect-eb-status-KAFKA_CONNECTOR_yjqC8K5ewC&quot;,
         *         &quot;consumer.group.id&quot;: &quot;connector-eb-cluster-KAFKA_CONNECTOR_yjqC8K5ewC-mongo-sink&quot;,
         *         &quot;bootstrap.servers&quot;: &quot;alikafka-post:9092&quot;
         *       }</p>
         */
        @NameInMap("WorkerParameters")
        public java.util.Map<String, ?> workerParameters;

        public static CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters self = new CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters setConnectorPackageUrl(String connectorPackageUrl) {
            this.connectorPackageUrl = connectorPackageUrl;
            return this;
        }
        public String getConnectorPackageUrl() {
            return this.connectorPackageUrl;
        }

        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters setConnectorParameters(CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters connectorParameters) {
            this.connectorParameters = connectorParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParametersConnectorParameters getConnectorParameters() {
            return this.connectorParameters;
        }

        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters setWorkerParameters(java.util.Map<String, ?> workerParameters) {
            this.workerParameters = workerParameters;
            return this;
        }
        public java.util.Map<String, ?> getWorkerParameters() {
            return this.workerParameters;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters extends TeaModel {
        /**
         * <p>The instance ID of MSMQ for Apache Kafka.</p>
         * 
         * <strong>example:</strong>
         * <p>r-8vb64581862c****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        public static CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters self = new CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceDTSParameters extends TeaModel {
        /**
         * <p>The network address and port number of the data subscription channel.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;BrokerUrl&quot;</p>
         */
        @NameInMap("BrokerUrl")
        public String brokerUrl;

        /**
         * <p>The consumption checkpoint, which is the timestamp when the SDK client consumes the first piece of data. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1620962769</p>
         */
        @NameInMap("InitCheckPoint")
        public Long initCheckPoint;

        /**
         * <p>The password of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The consumer group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>HD3</p>
         */
        @NameInMap("Sid")
        public String sid;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>f86e5814-b223-482c-b768-3b873297****</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The subscription topic of the data subscription channel.</p>
         * 
         * <strong>example:</strong>
         * <p>LTC_CACHE_PRD</p>
         */
        @NameInMap("Topic")
        public String topic;

        /**
         * <p>The username of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Username")
        public String username;

        public static CreateEventStreamingRequestSourceSourceDTSParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceDTSParameters self = new CreateEventStreamingRequestSourceSourceDTSParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setBrokerUrl(String brokerUrl) {
            this.brokerUrl = brokerUrl;
            return this;
        }
        public String getBrokerUrl() {
            return this.brokerUrl;
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setInitCheckPoint(Long initCheckPoint) {
            this.initCheckPoint = initCheckPoint;
            return this;
        }
        public Long getInitCheckPoint() {
            return this.initCheckPoint;
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setSid(String sid) {
            this.sid = sid;
            return this;
        }
        public String getSid() {
            return this.sid;
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSourceSourceDTSParameters setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceEventBusParameters extends TeaModel {
        /**
         * <p>The name of the event bus.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;EventBusName&quot;</p>
         */
        @NameInMap("EventBusName")
        public String eventBusName;

        /**
         * <p>The name of the event rule.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;EventRuleName&quot;</p>
         */
        @NameInMap("EventRuleName")
        public String eventRuleName;

        public static CreateEventStreamingRequestSourceSourceEventBusParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceEventBusParameters self = new CreateEventStreamingRequestSourceSourceEventBusParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceEventBusParameters setEventBusName(String eventBusName) {
            this.eventBusName = eventBusName;
            return this;
        }
        public String getEventBusName() {
            return this.eventBusName;
        }

        public CreateEventStreamingRequestSourceSourceEventBusParameters setEventRuleName(String eventRuleName) {
            this.eventRuleName = eventRuleName;
            return this;
        }
        public String getEventRuleName() {
            return this.eventRuleName;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceKafkaParameters extends TeaModel {
        /**
         * <p>The group ID of the consumer that subscribes to the topic.</p>
         * 
         * <strong>example:</strong>
         * <p>DEFAULT_GROUP</p>
         */
        @NameInMap("ConsumerGroup")
        public String consumerGroup;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>r-8vb64581862c****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The network configuration. Default value: Default. For a VPC network, the value is PublicNetwork.</p>
         * 
         * <strong>example:</strong>
         * <p>Default</p>
         */
        @NameInMap("Network")
        public String network;

        /**
         * <p>The offset.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("OffsetReset")
        public String offsetReset;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The topic name.</p>
         * 
         * <strong>example:</strong>
         * <p>popvip_center_robot_order</p>
         */
        @NameInMap("Topic")
        public String topic;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The encoding and decoding format of the message body. Valid values:</p>
         * <ul>
         * <li>JSON</li>
         * <li>Text</li>
         * <li>Binary</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("ValueDataType")
        public String valueDataType;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceKafkaParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceKafkaParameters self = new CreateEventStreamingRequestSourceSourceKafkaParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setConsumerGroup(String consumerGroup) {
            this.consumerGroup = consumerGroup;
            return this;
        }
        public String getConsumerGroup() {
            return this.consumerGroup;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setNetwork(String network) {
            this.network = network;
            return this;
        }
        public String getNetwork() {
            return this.network;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setOffsetReset(String offsetReset) {
            this.offsetReset = offsetReset;
            return this;
        }
        public String getOffsetReset() {
            return this.offsetReset;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setValueDataType(String valueDataType) {
            this.valueDataType = valueDataType;
            return this;
        }
        public String getValueDataType() {
            return this.valueDataType;
        }

        public CreateEventStreamingRequestSourceSourceKafkaParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceMNSParameters extends TeaModel {
        /**
         * <p>Specifies whether to enable Base64 encoding. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsBase64Decode")
        public Boolean isBase64Decode;

        /**
         * <p>The queue name.</p>
         * 
         * <strong>example:</strong>
         * <p>queue_api_1642474203601</p>
         */
        @NameInMap("QueueName")
        public String queueName;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static CreateEventStreamingRequestSourceSourceMNSParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceMNSParameters self = new CreateEventStreamingRequestSourceSourceMNSParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceMNSParameters setIsBase64Decode(Boolean isBase64Decode) {
            this.isBase64Decode = isBase64Decode;
            return this;
        }
        public Boolean getIsBase64Decode() {
            return this.isBase64Decode;
        }

        public CreateEventStreamingRequestSourceSourceMNSParameters setQueueName(String queueName) {
            this.queueName = queueName;
            return this;
        }
        public String getQueueName() {
            return this.queueName;
        }

        public CreateEventStreamingRequestSourceSourceMNSParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceMQTTParameters extends TeaModel {
        /**
         * <p>The encoding format of the message. Valid values:</p>
         * <ul>
         * <li>JSON</li>
         * <li>Text</li>
         * <li>Binary</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("BodyDataType")
        public String bodyDataType;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>r-bp1b5ncun5lqer****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shenzhen</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The topic of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>CANAL_VICUTU_UAT</p>
         */
        @NameInMap("Topic")
        public String topic;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceMQTTParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceMQTTParameters self = new CreateEventStreamingRequestSourceSourceMQTTParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setBodyDataType(String bodyDataType) {
            this.bodyDataType = bodyDataType;
            return this;
        }
        public String getBodyDataType() {
            return this.bodyDataType;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceMQTTParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceOSSParameters extends TeaModel {
        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>bucket_abc</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The delimiter. In chunk loading mode, this delimiter is used as the chunk identifier for text. By default, the line feed (
         * ) is used as the delimiter.</p>
         * 
         * <strong>example:</strong>
         * <p>\n</p>
         */
        @NameInMap("Delimiter")
        public String delimiter;

        /**
         * <p>The file extension whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;pdf&quot;,&quot;docx&quot;]</p>
         */
        @NameInMap("FileExtensions")
        public java.util.List<String> fileExtensions;

        /**
         * <p>The document loader.</p>
         * 
         * <strong>example:</strong>
         * <p>TextLoader</p>
         */
        @NameInMap("LoadFormat")
        public String loadFormat;

        /**
         * <p>The data loading mode. Valid values:</p>
         * <ul>
         * <li>single: Single-document loading.</li>
         * <li>element: Chunk loading.
         * Default value: single.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>single</p>
         */
        @NameInMap("LoadMode")
        public String loadMode;

        /**
         * <p>The file path prefix.</p>
         * 
         * <strong>example:</strong>
         * <p>fun/document/</p>
         */
        @NameInMap("Prefix")
        public String prefix;

        /**
         * <p>The name of the role that provides authorization for the event bus EventBridge to read OSS files. The role must have at least read-only permissions on OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>eventbridge_oss_role</p>
         */
        @NameInMap("RoleName")
        public String roleName;

        public static CreateEventStreamingRequestSourceSourceOSSParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceOSSParameters self = new CreateEventStreamingRequestSourceSourceOSSParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setDelimiter(String delimiter) {
            this.delimiter = delimiter;
            return this;
        }
        public String getDelimiter() {
            return this.delimiter;
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setFileExtensions(java.util.List<String> fileExtensions) {
            this.fileExtensions = fileExtensions;
            return this;
        }
        public java.util.List<String> getFileExtensions() {
            return this.fileExtensions;
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setLoadFormat(String loadFormat) {
            this.loadFormat = loadFormat;
            return this;
        }
        public String getLoadFormat() {
            return this.loadFormat;
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setLoadMode(String loadMode) {
            this.loadMode = loadMode;
            return this;
        }
        public String getLoadMode() {
            return this.loadMode;
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setPrefix(String prefix) {
            this.prefix = prefix;
            return this;
        }
        public String getPrefix() {
            return this.prefix;
        }

        public CreateEventStreamingRequestSourceSourceOSSParameters setRoleName(String roleName) {
            this.roleName = roleName;
            return this;
        }
        public String getRoleName() {
            return this.roleName;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters extends TeaModel {
        /**
         * <p>The authentication type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACL</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The encoding format of the message. Valid values:</p>
         * <ul>
         * <li>JSON</li>
         * <li>Text</li>
         * <li>Binary</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("BodyDataType")
        public String bodyDataType;

        /**
         * <p>The endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;Endpoint&quot;</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The password of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The queue name.</p>
         * 
         * <strong>example:</strong>
         * <p>queue_api_1642474203601</p>
         */
        @NameInMap("QueueName")
        public String queueName;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The username of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("Username")
        public String username;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The name of the message vhost for the MSMQ RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>eb-connect</p>
         */
        @NameInMap("VirtualHostName")
        public String virtualHostName;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters self = new CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setBodyDataType(String bodyDataType) {
            this.bodyDataType = bodyDataType;
            return this;
        }
        public String getBodyDataType() {
            return this.bodyDataType;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setQueueName(String queueName) {
            this.queueName = queueName;
            return this;
        }
        public String getQueueName() {
            return this.queueName;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setVirtualHostName(String virtualHostName) {
            this.virtualHostName = virtualHostName;
            return this;
        }
        public String getVirtualHostName() {
            return this.virtualHostName;
        }

        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourcePrometheusParameters extends TeaModel {
        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c83555068b6******ad213f565f209</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The data type.</p>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The external labels.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;ExternalLabels&quot;</p>
         */
        @NameInMap("ExternalLabels")
        public String externalLabels;

        /**
         * <p>The labels.</p>
         * 
         * <strong>example:</strong>
         * <p><strong>name</strong>=.*</p>
         */
        @NameInMap("Labels")
        public String labels;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>When you grant authorization for the event bus EventBridge to use this role to read SLS log content, the following conditions must be met: when you create the role for the service in the Resource Access Management (RAM) console, you must select Alibaba Cloud Service, and select the event bus as the trusted service.</p>
         * 
         * <strong>example:</strong>
         * <p>eventbridge_oss_role</p>
         */
        @NameInMap("RoleName")
        public String roleName;

        public static CreateEventStreamingRequestSourceSourcePrometheusParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourcePrometheusParameters self = new CreateEventStreamingRequestSourceSourcePrometheusParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourcePrometheusParameters setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public CreateEventStreamingRequestSourceSourcePrometheusParameters setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public CreateEventStreamingRequestSourceSourcePrometheusParameters setExternalLabels(String externalLabels) {
            this.externalLabels = externalLabels;
            return this;
        }
        public String getExternalLabels() {
            return this.externalLabels;
        }

        public CreateEventStreamingRequestSourceSourcePrometheusParameters setLabels(String labels) {
            this.labels = labels;
            return this;
        }
        public String getLabels() {
            return this.labels;
        }

        public CreateEventStreamingRequestSourceSourcePrometheusParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourcePrometheusParameters setRoleName(String roleName) {
            this.roleName = roleName;
            return this;
        }
        public String getRoleName() {
            return this.roleName;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceRabbitMQParameters extends TeaModel {
        /**
         * <p>The instance ID of the MSMQ message queue RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>gtm-cn-k2c2yfg****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The name of the queue in the MSMQ message queue RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>demo</p>
         */
        @NameInMap("QueueName")
        public String queueName;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1iv19sp1msc7zot4****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The list of vSwitch IDs for the Kafka source.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp179l3llg3jjxwrq72****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The name of the vhost in the MSMQ message queue RabbitMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>eb-connect</p>
         */
        @NameInMap("VirtualHostName")
        public String virtualHostName;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-8vblalsi0vbhizr77****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceRabbitMQParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceRabbitMQParameters self = new CreateEventStreamingRequestSourceSourceRabbitMQParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setQueueName(String queueName) {
            this.queueName = queueName;
            return this;
        }
        public String getQueueName() {
            return this.queueName;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setVirtualHostName(String virtualHostName) {
            this.virtualHostName = virtualHostName;
            return this;
        }
        public String getVirtualHostName() {
            return this.virtualHostName;
        }

        public CreateEventStreamingRequestSourceSourceRabbitMQParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters extends TeaModel {
        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>r-8vb64581862c****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud_4</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The message topic.</p>
         */
        @NameInMap("Topics")
        public java.util.List<String> topics;

        public static CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters self = new CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters setTopics(java.util.List<String> topics) {
            this.topics = topics;
            return this;
        }
        public java.util.List<String> getTopics() {
            return this.topics;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceRocketMQParameters extends TeaModel {
        /**
         * <p>The authentication type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACL</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The message encoding format. Valid values:</p>
         * <ul>
         * <li>JSON</li>
         * <li>Text</li>
         * <li>Binary</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        @NameInMap("BodyDataType")
        public String bodyDataType;

        /**
         * <p>The SQL filter statement.</p>
         * 
         * <strong>example:</strong>
         * <p>index &gt; 10</p>
         */
        @NameInMap("FilterSql")
        public String filterSql;

        /**
         * <p>The message filtering type.</p>
         * 
         * <strong>example:</strong>
         * <p>Tag</p>
         */
        @NameInMap("FilterType")
        public String filterType;

        /**
         * <p>The group ID of the MSMQ message queue RocketMQ instance.</p>
         * 
         * <strong>example:</strong>
         * <p>GID_group1</p>
         */
        @NameInMap("GroupID")
        public String groupID;

        /**
         * <p>The endpoint of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>reg****-vpc.cn-zhangjiakou.aliyuncs.com</p>
         */
        @NameInMap("InstanceEndpoint")
        public String instanceEndpoint;

        /**
         * <p>The region to which the MSMQ message queue RocketMQ instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default_C56C36026****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The network information of the instance. Valid values:</p>
         * <ul>
         * <li>PublicNetwork</li>
         * <li>PrivateNetwork</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PublicNetwork</p>
         */
        @NameInMap("InstanceNetwork")
        public String instanceNetwork;

        /**
         * <p>The password of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("InstancePassword")
        public String instancePassword;

        /**
         * <p>The security group information of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-m5edtu24f12345****</p>
         */
        @NameInMap("InstanceSecurityGroupId")
        public String instanceSecurityGroupId;

        /**
         * <p>The instance type. Valid values:</p>
         * <ul>
         * <li>Cloud_4: Alibaba Cloud RocketMQ 4.0 instance (default).</li>
         * <li>Cloud_5: Alibaba Cloud RocketMQ 5.0 instance.</li>
         * <li>SelfBuilt: Self-managed Apache RocketMQ cluster.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Cloud_4</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The username of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        @NameInMap("InstanceUsername")
        public String instanceUsername;

        /**
         * <p>The vSwitch information of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-m5ev8asdc6h123456****</p>
         */
        @NameInMap("InstanceVSwitchIds")
        public String instanceVSwitchIds;

        /**
         * <p>The VPC information of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-m5e3sv4b12345****</p>
         */
        @NameInMap("InstanceVpcId")
        public String instanceVpcId;

        /**
         * <p>The network type. Valid values:</p>
         * <ul>
         * <li>PublicNetwork</li>
         * <li>PrivateNetwork</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PrivateNetwork</p>
         */
        @NameInMap("Network")
        public String network;

        /**
         * <p>The consumption offset of the message. Valid values:</p>
         * <ul>
         * <li>CONSUME_FROM_LAST_OFFSET: Consumes from the latest offset.</li>
         * <li>CONSUME_FROM_FIRST_OFFSET: Consumes from the earliest offset.</li>
         * <li>CONSUME_FROM_TIMESTAMP: Consumes from the offset at a specified point in time.</li>
         * </ul>
         * <p>Default value: CONSUME_FROM_LAST_OFFSET.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSUMEFROMLAST_OFFSET</p>
         */
        @NameInMap("Offset")
        public String offset;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-qingdao</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group of the cross-border task.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-m5edtu24f12345****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The filter tag of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The timestamp. This parameter takes effect only when the Offset parameter is set to CONSUME_FROM_TIMESTAMP.</p>
         * 
         * <strong>example:</strong>
         * <p>1670656652009</p>
         */
        @NameInMap("Timestamp")
        public Long timestamp;

        /**
         * <p>The topic of the message service.</p>
         * 
         * <strong>example:</strong>
         * <p>Topic_publicRule_api_1667273421288</p>
         */
        @NameInMap("Topic")
        public String topic;

        /**
         * <p>The vSwitch IDs of the cross-border task.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-m5ev8asdc6h12345****</p>
         */
        @NameInMap("VSwitchIds")
        public String vSwitchIds;

        /**
         * <p>The VPC ID of the cross-border task.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-m5e3sv4b12345****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateEventStreamingRequestSourceSourceRocketMQParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceRocketMQParameters self = new CreateEventStreamingRequestSourceSourceRocketMQParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setBodyDataType(String bodyDataType) {
            this.bodyDataType = bodyDataType;
            return this;
        }
        public String getBodyDataType() {
            return this.bodyDataType;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setFilterSql(String filterSql) {
            this.filterSql = filterSql;
            return this;
        }
        public String getFilterSql() {
            return this.filterSql;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setFilterType(String filterType) {
            this.filterType = filterType;
            return this;
        }
        public String getFilterType() {
            return this.filterType;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setGroupID(String groupID) {
            this.groupID = groupID;
            return this;
        }
        public String getGroupID() {
            return this.groupID;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceEndpoint(String instanceEndpoint) {
            this.instanceEndpoint = instanceEndpoint;
            return this;
        }
        public String getInstanceEndpoint() {
            return this.instanceEndpoint;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceNetwork(String instanceNetwork) {
            this.instanceNetwork = instanceNetwork;
            return this;
        }
        public String getInstanceNetwork() {
            return this.instanceNetwork;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstancePassword(String instancePassword) {
            this.instancePassword = instancePassword;
            return this;
        }
        public String getInstancePassword() {
            return this.instancePassword;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceSecurityGroupId(String instanceSecurityGroupId) {
            this.instanceSecurityGroupId = instanceSecurityGroupId;
            return this;
        }
        public String getInstanceSecurityGroupId() {
            return this.instanceSecurityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceUsername(String instanceUsername) {
            this.instanceUsername = instanceUsername;
            return this;
        }
        public String getInstanceUsername() {
            return this.instanceUsername;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceVSwitchIds(String instanceVSwitchIds) {
            this.instanceVSwitchIds = instanceVSwitchIds;
            return this;
        }
        public String getInstanceVSwitchIds() {
            return this.instanceVSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setInstanceVpcId(String instanceVpcId) {
            this.instanceVpcId = instanceVpcId;
            return this;
        }
        public String getInstanceVpcId() {
            return this.instanceVpcId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setNetwork(String network) {
            this.network = network;
            return this;
        }
        public String getNetwork() {
            return this.network;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setOffset(String offset) {
            this.offset = offset;
            return this;
        }
        public String getOffset() {
            return this.offset;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public Long getTimestamp() {
            return this.timestamp;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setVSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public String getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateEventStreamingRequestSourceSourceRocketMQParameters setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateEventStreamingRequestSourceSourceSLSParameters extends TeaModel {
        /**
         * <p>The starting consumption checkpoint. You can set this parameter to begin or end to consume from the earliest or latest checkpoint. You can also specify a time in seconds to start consumption.</p>
         * 
         * <strong>example:</strong>
         * <p>end</p>
         */
        @NameInMap("ConsumePosition")
        public String consumePosition;

        /**
         * <p>The Simple Log Service Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>sas-log</p>
         */
        @NameInMap("LogStore")
        public String logStore;

        /**
         * <p>The Simple Log Service project.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Project")
        public String project;

        /**
         * <p>When you grant authorization for the event bus EventBridge to use this role to read SLS log content, the following conditions must be met: when you create the role for the service in the Resource Access Management (RAM) console, you must select Alibaba Cloud Service, and select the event bus as the trusted service.</p>
         * 
         * <strong>example:</strong>
         * <p>testRole</p>
         */
        @NameInMap("RoleName")
        public String roleName;

        public static CreateEventStreamingRequestSourceSourceSLSParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSourceSourceSLSParameters self = new CreateEventStreamingRequestSourceSourceSLSParameters();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSourceSourceSLSParameters setConsumePosition(String consumePosition) {
            this.consumePosition = consumePosition;
            return this;
        }
        public String getConsumePosition() {
            return this.consumePosition;
        }

        public CreateEventStreamingRequestSourceSourceSLSParameters setLogStore(String logStore) {
            this.logStore = logStore;
            return this;
        }
        public String getLogStore() {
            return this.logStore;
        }

        public CreateEventStreamingRequestSourceSourceSLSParameters setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public CreateEventStreamingRequestSourceSourceSLSParameters setRoleName(String roleName) {
            this.roleName = roleName;
            return this;
        }
        public String getRoleName() {
            return this.roleName;
        }

    }

    public static class CreateEventStreamingRequestSource extends TeaModel {
        /**
         * <p>The open-source Kafka parameter settings.</p>
         */
        @NameInMap("SourceApacheKafkaParameters")
        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters sourceApacheKafkaParameters;

        /**
         * <p>The source RocketMQ Checkpoint source.</p>
         */
        @NameInMap("SourceApacheRocketMQCheckpointParameters")
        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters sourceApacheRocketMQCheckpointParameters;

        /**
         * <p>The custom Apache Kafka connector event source.</p>
         */
        @NameInMap("SourceCustomizedKafkaConnectorParameters")
        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters sourceCustomizedKafkaConnectorParameters;

        /**
         * <p>The custom Kafka event source.</p>
         */
        @NameInMap("SourceCustomizedKafkaParameters")
        public CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters sourceCustomizedKafkaParameters;

        /**
         * <p>The Source DTS event source.</p>
         */
        @NameInMap("SourceDTSParameters")
        public CreateEventStreamingRequestSourceSourceDTSParameters sourceDTSParameters;

        /**
         * <p>The configuration parameters when the event stream source is a DingTalk knowledge base. These parameters are passed only when the Source type is DingTalk knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AppKey&quot;:&quot;dingxxxxxxxxxxxx&quot;,&quot;WorkspaceName&quot;:&quot;产品文档中心&quot;,&quot;LoadMode&quot;:&quot;single&quot;}</p>
         */
        @NameInMap("SourceDingTalkDocsParameters")
        public SourceDingTalkDocsParameters sourceDingTalkDocsParameters;

        /**
         * <p>The event bus source parameters.</p>
         */
        @NameInMap("SourceEventBusParameters")
        public CreateEventStreamingRequestSourceSourceEventBusParameters sourceEventBusParameters;

        /**
         * <p>The Lark document source parameters.</p>
         */
        @NameInMap("SourceFeiShuDocsParameters")
        public SourceFeiShuDocsParameters sourceFeiShuDocsParameters;

        /**
         * <p>The JDBC data source parameters.</p>
         */
        @NameInMap("SourceJDBCParameters")
        public SourceJDBCParameters sourceJDBCParameters;

        /**
         * <p>The source Kafka source.</p>
         */
        @NameInMap("SourceKafkaParameters")
        public CreateEventStreamingRequestSourceSourceKafkaParameters sourceKafkaParameters;

        /**
         * <p>The source MNS parameters.</p>
         */
        @NameInMap("SourceMNSParameters")
        public CreateEventStreamingRequestSourceSourceMNSParameters sourceMNSParameters;

        /**
         * <p>The Source MQTT event source.</p>
         */
        @NameInMap("SourceMQTTParameters")
        public CreateEventStreamingRequestSourceSourceMQTTParameters sourceMQTTParameters;

        /**
         * <p>The MySQL data source parameters.</p>
         */
        @NameInMap("SourceMySQLParameters")
        public SourceMySQLParameters sourceMySQLParameters;

        /**
         * <p>The OSS event source.</p>
         */
        @NameInMap("SourceOSSParameters")
        public CreateEventStreamingRequestSourceSourceOSSParameters sourceOSSParameters;

        /**
         * <p>The self-managed RabbitMQ source parameters.</p>
         */
        @NameInMap("SourceOpenSourceRabbitMQParameters")
        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters sourceOpenSourceRabbitMQParameters;

        /**
         * <p>The PostgreSQL data source parameters.</p>
         */
        @NameInMap("SourcePostgreSQLParameters")
        public SourcePostgreSQLParameters sourcePostgreSQLParameters;

        /**
         * <p>The Source Prometheus event source.</p>
         */
        @NameInMap("SourcePrometheusParameters")
        public CreateEventStreamingRequestSourceSourcePrometheusParameters sourcePrometheusParameters;

        /**
         * <p>The MSMQ RabbitMQ message metadata source parameters.</p>
         */
        @NameInMap("SourceRabbitMQMetaParameters")
        public SourceRabbitMQMetaParameters sourceRabbitMQMetaParameters;

        /**
         * <p>The MSMQ RabbitMQ message synchronization source parameters.</p>
         */
        @NameInMap("SourceRabbitMQMsgSyncParameters")
        public SourceRabbitMQMsgSyncParameters sourceRabbitMQMsgSyncParameters;

        /**
         * <p>The source RabbitMQ source.</p>
         */
        @NameInMap("SourceRabbitMQParameters")
        public CreateEventStreamingRequestSourceSourceRabbitMQParameters sourceRabbitMQParameters;

        /**
         * <p>The source RocketMQ Checkpoint source.</p>
         */
        @NameInMap("SourceRocketMQCheckpointParameters")
        public CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters sourceRocketMQCheckpointParameters;

        /**
         * <p>The source RocketMQ source.</p>
         */
        @NameInMap("SourceRocketMQParameters")
        public CreateEventStreamingRequestSourceSourceRocketMQParameters sourceRocketMQParameters;

        /**
         * <p>The Source SLS event source.</p>
         */
        @NameInMap("SourceSLSParameters")
        public CreateEventStreamingRequestSourceSourceSLSParameters sourceSLSParameters;

        public static CreateEventStreamingRequestSource build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestSource self = new CreateEventStreamingRequestSource();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestSource setSourceApacheKafkaParameters(CreateEventStreamingRequestSourceSourceApacheKafkaParameters sourceApacheKafkaParameters) {
            this.sourceApacheKafkaParameters = sourceApacheKafkaParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceApacheKafkaParameters getSourceApacheKafkaParameters() {
            return this.sourceApacheKafkaParameters;
        }

        public CreateEventStreamingRequestSource setSourceApacheRocketMQCheckpointParameters(CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters sourceApacheRocketMQCheckpointParameters) {
            this.sourceApacheRocketMQCheckpointParameters = sourceApacheRocketMQCheckpointParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceApacheRocketMQCheckpointParameters getSourceApacheRocketMQCheckpointParameters() {
            return this.sourceApacheRocketMQCheckpointParameters;
        }

        public CreateEventStreamingRequestSource setSourceCustomizedKafkaConnectorParameters(CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters sourceCustomizedKafkaConnectorParameters) {
            this.sourceCustomizedKafkaConnectorParameters = sourceCustomizedKafkaConnectorParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceCustomizedKafkaConnectorParameters getSourceCustomizedKafkaConnectorParameters() {
            return this.sourceCustomizedKafkaConnectorParameters;
        }

        public CreateEventStreamingRequestSource setSourceCustomizedKafkaParameters(CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters sourceCustomizedKafkaParameters) {
            this.sourceCustomizedKafkaParameters = sourceCustomizedKafkaParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceCustomizedKafkaParameters getSourceCustomizedKafkaParameters() {
            return this.sourceCustomizedKafkaParameters;
        }

        public CreateEventStreamingRequestSource setSourceDTSParameters(CreateEventStreamingRequestSourceSourceDTSParameters sourceDTSParameters) {
            this.sourceDTSParameters = sourceDTSParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceDTSParameters getSourceDTSParameters() {
            return this.sourceDTSParameters;
        }

        public CreateEventStreamingRequestSource setSourceDingTalkDocsParameters(SourceDingTalkDocsParameters sourceDingTalkDocsParameters) {
            this.sourceDingTalkDocsParameters = sourceDingTalkDocsParameters;
            return this;
        }
        public SourceDingTalkDocsParameters getSourceDingTalkDocsParameters() {
            return this.sourceDingTalkDocsParameters;
        }

        public CreateEventStreamingRequestSource setSourceEventBusParameters(CreateEventStreamingRequestSourceSourceEventBusParameters sourceEventBusParameters) {
            this.sourceEventBusParameters = sourceEventBusParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceEventBusParameters getSourceEventBusParameters() {
            return this.sourceEventBusParameters;
        }

        public CreateEventStreamingRequestSource setSourceFeiShuDocsParameters(SourceFeiShuDocsParameters sourceFeiShuDocsParameters) {
            this.sourceFeiShuDocsParameters = sourceFeiShuDocsParameters;
            return this;
        }
        public SourceFeiShuDocsParameters getSourceFeiShuDocsParameters() {
            return this.sourceFeiShuDocsParameters;
        }

        public CreateEventStreamingRequestSource setSourceJDBCParameters(SourceJDBCParameters sourceJDBCParameters) {
            this.sourceJDBCParameters = sourceJDBCParameters;
            return this;
        }
        public SourceJDBCParameters getSourceJDBCParameters() {
            return this.sourceJDBCParameters;
        }

        public CreateEventStreamingRequestSource setSourceKafkaParameters(CreateEventStreamingRequestSourceSourceKafkaParameters sourceKafkaParameters) {
            this.sourceKafkaParameters = sourceKafkaParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceKafkaParameters getSourceKafkaParameters() {
            return this.sourceKafkaParameters;
        }

        public CreateEventStreamingRequestSource setSourceMNSParameters(CreateEventStreamingRequestSourceSourceMNSParameters sourceMNSParameters) {
            this.sourceMNSParameters = sourceMNSParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceMNSParameters getSourceMNSParameters() {
            return this.sourceMNSParameters;
        }

        public CreateEventStreamingRequestSource setSourceMQTTParameters(CreateEventStreamingRequestSourceSourceMQTTParameters sourceMQTTParameters) {
            this.sourceMQTTParameters = sourceMQTTParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceMQTTParameters getSourceMQTTParameters() {
            return this.sourceMQTTParameters;
        }

        public CreateEventStreamingRequestSource setSourceMySQLParameters(SourceMySQLParameters sourceMySQLParameters) {
            this.sourceMySQLParameters = sourceMySQLParameters;
            return this;
        }
        public SourceMySQLParameters getSourceMySQLParameters() {
            return this.sourceMySQLParameters;
        }

        public CreateEventStreamingRequestSource setSourceOSSParameters(CreateEventStreamingRequestSourceSourceOSSParameters sourceOSSParameters) {
            this.sourceOSSParameters = sourceOSSParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceOSSParameters getSourceOSSParameters() {
            return this.sourceOSSParameters;
        }

        public CreateEventStreamingRequestSource setSourceOpenSourceRabbitMQParameters(CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters sourceOpenSourceRabbitMQParameters) {
            this.sourceOpenSourceRabbitMQParameters = sourceOpenSourceRabbitMQParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceOpenSourceRabbitMQParameters getSourceOpenSourceRabbitMQParameters() {
            return this.sourceOpenSourceRabbitMQParameters;
        }

        public CreateEventStreamingRequestSource setSourcePostgreSQLParameters(SourcePostgreSQLParameters sourcePostgreSQLParameters) {
            this.sourcePostgreSQLParameters = sourcePostgreSQLParameters;
            return this;
        }
        public SourcePostgreSQLParameters getSourcePostgreSQLParameters() {
            return this.sourcePostgreSQLParameters;
        }

        public CreateEventStreamingRequestSource setSourcePrometheusParameters(CreateEventStreamingRequestSourceSourcePrometheusParameters sourcePrometheusParameters) {
            this.sourcePrometheusParameters = sourcePrometheusParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourcePrometheusParameters getSourcePrometheusParameters() {
            return this.sourcePrometheusParameters;
        }

        public CreateEventStreamingRequestSource setSourceRabbitMQMetaParameters(SourceRabbitMQMetaParameters sourceRabbitMQMetaParameters) {
            this.sourceRabbitMQMetaParameters = sourceRabbitMQMetaParameters;
            return this;
        }
        public SourceRabbitMQMetaParameters getSourceRabbitMQMetaParameters() {
            return this.sourceRabbitMQMetaParameters;
        }

        public CreateEventStreamingRequestSource setSourceRabbitMQMsgSyncParameters(SourceRabbitMQMsgSyncParameters sourceRabbitMQMsgSyncParameters) {
            this.sourceRabbitMQMsgSyncParameters = sourceRabbitMQMsgSyncParameters;
            return this;
        }
        public SourceRabbitMQMsgSyncParameters getSourceRabbitMQMsgSyncParameters() {
            return this.sourceRabbitMQMsgSyncParameters;
        }

        public CreateEventStreamingRequestSource setSourceRabbitMQParameters(CreateEventStreamingRequestSourceSourceRabbitMQParameters sourceRabbitMQParameters) {
            this.sourceRabbitMQParameters = sourceRabbitMQParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceRabbitMQParameters getSourceRabbitMQParameters() {
            return this.sourceRabbitMQParameters;
        }

        public CreateEventStreamingRequestSource setSourceRocketMQCheckpointParameters(CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters sourceRocketMQCheckpointParameters) {
            this.sourceRocketMQCheckpointParameters = sourceRocketMQCheckpointParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceRocketMQCheckpointParameters getSourceRocketMQCheckpointParameters() {
            return this.sourceRocketMQCheckpointParameters;
        }

        public CreateEventStreamingRequestSource setSourceRocketMQParameters(CreateEventStreamingRequestSourceSourceRocketMQParameters sourceRocketMQParameters) {
            this.sourceRocketMQParameters = sourceRocketMQParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceRocketMQParameters getSourceRocketMQParameters() {
            return this.sourceRocketMQParameters;
        }

        public CreateEventStreamingRequestSource setSourceSLSParameters(CreateEventStreamingRequestSourceSourceSLSParameters sourceSLSParameters) {
            this.sourceSLSParameters = sourceSLSParameters;
            return this;
        }
        public CreateEventStreamingRequestSourceSourceSLSParameters getSourceSLSParameters() {
            return this.sourceSLSParameters;
        }

    }

    public static class CreateEventStreamingRequestTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>env</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>prod</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEventStreamingRequestTags build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestTags self = new CreateEventStreamingRequestTags();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateEventStreamingRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEventStreamingRequestTransforms extends TeaModel {
        /**
         * <p>The AI local text chunking parameters.</p>
         */
        @NameInMap("AiChunkTransformParameters")
        public AiChunkTransformParameters aiChunkTransformParameters;

        /**
         * <p>The AI text classification parameters.</p>
         */
        @NameInMap("AiClassifyTransformParameters")
        public AiClassifyTransformParameters aiClassifyTransformParameters;

        /**
         * <p>The AI embedding parameters.</p>
         */
        @NameInMap("AiEmbedTransformParameters")
        public AiEmbedTransformParameters aiEmbedTransformParameters;

        /**
         * <p>The AI information extraction parameters.</p>
         */
        @NameInMap("AiExtractTransformParameters")
        public AiExtractTransformParameters aiExtractTransformParameters;

        /**
         * <p>The AI conditional filtering parameters.</p>
         */
        @NameInMap("AiFilterTransformParameters")
        public AiFilterTransformParameters aiFilterTransformParameters;

        /**
         * <p>The AI semantic chunking parameters.</p>
         */
        @NameInMap("AiPrepSearchTransformParameters")
        public AiPrepSearchTransformParameters aiPrepSearchTransformParameters;

        /**
         * <p>The AI data masking parameters.</p>
         */
        @NameInMap("AiRedactTransformParameters")
        public AiRedactTransformParameters aiRedactTransformParameters;

        /**
         * <p>The AI emotion analysis parameters.</p>
         */
        @NameInMap("AiSentimentAnalysisTransformParameters")
        public AiSentimentAnalysisTransformParameters aiSentimentAnalysisTransformParameters;

        /**
         * <p>The AI summarization parameters.</p>
         */
        @NameInMap("AiSummarizeTransformParameters")
        public AiSummarizeTransformParameters aiSummarizeTransformParameters;

        /**
         * <p>The AI translation parameters.</p>
         */
        @NameInMap("AiTranslateTransformParameters")
        public AiTranslateTransformParameters aiTranslateTransformParameters;

        /**
         * <p>The ARN of the cloud service, such as the ARN of a function in Function Compute.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:fc:cn-hangzhou:*****:services/demo-service.LATEST/functions/demo-func</p>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The Model Studio agent transform parameters.</p>
         */
        @NameInMap("BaiLianAgentTransformParameters")
        public BaiLianAgentTransformParameters baiLianAgentTransformParameters;

        /**
         * <p>The DashScope model transform parameters.</p>
         */
        @NameInMap("DashScopeTransformParameters")
        public DashScopeTransformParameters dashScopeTransformParameters;

        /**
         * <p>The embedding transform parameters.</p>
         */
        @NameInMap("EmbeddingTransformParameters")
        public EmbeddingTransformParameters embeddingTransformParameters;

        public static CreateEventStreamingRequestTransforms build(java.util.Map<String, ?> map) throws Exception {
            CreateEventStreamingRequestTransforms self = new CreateEventStreamingRequestTransforms();
            return TeaModel.build(map, self);
        }

        public CreateEventStreamingRequestTransforms setAiChunkTransformParameters(AiChunkTransformParameters aiChunkTransformParameters) {
            this.aiChunkTransformParameters = aiChunkTransformParameters;
            return this;
        }
        public AiChunkTransformParameters getAiChunkTransformParameters() {
            return this.aiChunkTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiClassifyTransformParameters(AiClassifyTransformParameters aiClassifyTransformParameters) {
            this.aiClassifyTransformParameters = aiClassifyTransformParameters;
            return this;
        }
        public AiClassifyTransformParameters getAiClassifyTransformParameters() {
            return this.aiClassifyTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiEmbedTransformParameters(AiEmbedTransformParameters aiEmbedTransformParameters) {
            this.aiEmbedTransformParameters = aiEmbedTransformParameters;
            return this;
        }
        public AiEmbedTransformParameters getAiEmbedTransformParameters() {
            return this.aiEmbedTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiExtractTransformParameters(AiExtractTransformParameters aiExtractTransformParameters) {
            this.aiExtractTransformParameters = aiExtractTransformParameters;
            return this;
        }
        public AiExtractTransformParameters getAiExtractTransformParameters() {
            return this.aiExtractTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiFilterTransformParameters(AiFilterTransformParameters aiFilterTransformParameters) {
            this.aiFilterTransformParameters = aiFilterTransformParameters;
            return this;
        }
        public AiFilterTransformParameters getAiFilterTransformParameters() {
            return this.aiFilterTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiPrepSearchTransformParameters(AiPrepSearchTransformParameters aiPrepSearchTransformParameters) {
            this.aiPrepSearchTransformParameters = aiPrepSearchTransformParameters;
            return this;
        }
        public AiPrepSearchTransformParameters getAiPrepSearchTransformParameters() {
            return this.aiPrepSearchTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiRedactTransformParameters(AiRedactTransformParameters aiRedactTransformParameters) {
            this.aiRedactTransformParameters = aiRedactTransformParameters;
            return this;
        }
        public AiRedactTransformParameters getAiRedactTransformParameters() {
            return this.aiRedactTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiSentimentAnalysisTransformParameters(AiSentimentAnalysisTransformParameters aiSentimentAnalysisTransformParameters) {
            this.aiSentimentAnalysisTransformParameters = aiSentimentAnalysisTransformParameters;
            return this;
        }
        public AiSentimentAnalysisTransformParameters getAiSentimentAnalysisTransformParameters() {
            return this.aiSentimentAnalysisTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiSummarizeTransformParameters(AiSummarizeTransformParameters aiSummarizeTransformParameters) {
            this.aiSummarizeTransformParameters = aiSummarizeTransformParameters;
            return this;
        }
        public AiSummarizeTransformParameters getAiSummarizeTransformParameters() {
            return this.aiSummarizeTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setAiTranslateTransformParameters(AiTranslateTransformParameters aiTranslateTransformParameters) {
            this.aiTranslateTransformParameters = aiTranslateTransformParameters;
            return this;
        }
        public AiTranslateTransformParameters getAiTranslateTransformParameters() {
            return this.aiTranslateTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public CreateEventStreamingRequestTransforms setBaiLianAgentTransformParameters(BaiLianAgentTransformParameters baiLianAgentTransformParameters) {
            this.baiLianAgentTransformParameters = baiLianAgentTransformParameters;
            return this;
        }
        public BaiLianAgentTransformParameters getBaiLianAgentTransformParameters() {
            return this.baiLianAgentTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setDashScopeTransformParameters(DashScopeTransformParameters dashScopeTransformParameters) {
            this.dashScopeTransformParameters = dashScopeTransformParameters;
            return this;
        }
        public DashScopeTransformParameters getDashScopeTransformParameters() {
            return this.dashScopeTransformParameters;
        }

        public CreateEventStreamingRequestTransforms setEmbeddingTransformParameters(EmbeddingTransformParameters embeddingTransformParameters) {
            this.embeddingTransformParameters = embeddingTransformParameters;
            return this;
        }
        public EmbeddingTransformParameters getEmbeddingTransformParameters() {
            return this.embeddingTransformParameters;
        }

    }

}
