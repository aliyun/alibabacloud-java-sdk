// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class CreateAiModelCardRequest extends TeaModel {
    /**
     * <p>The list of API paths supported by the model. Each item must include both path and type.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;path&quot;:&quot;/v1/chat/completions&quot;,&quot;type&quot;:&quot;OpenAICompatible&quot;}]</p>
     */
    @NameInMap("availablePaths")
    public java.util.List<CreateAiModelCardRequestAvailablePaths> availablePaths;

    /**
     * <p>The credit billing information of the model. Currently, only the fixed type is supported, and the billing unit is Credits per million tokens. If this parameter is not specified, all costs default to 0.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;fixed&quot;,&quot;inputCost&quot;:1.5,&quot;outputCost&quot;:3,&quot;cacheCost&quot;:0.5}</p>
     */
    @NameInMap("credit")
    public CreateAiModelCardRequestCredit credit;

    /**
     * <p>The model capability switches. The key must be the name of a model capability supported by API Gateway, and the value is a Boolean value.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;functionCalling&quot;:true,&quot;toolChoice&quot;:true,&quot;promptCaching&quot;:false}</p>
     */
    @NameInMap("features")
    public java.util.Map<String, ?> features;

    /**
     * <p>The AI gateway instance ID. The target instance must exist, belong to the current account, and be of the AI gateway type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-8c13d2b4f8a1</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The token limits and input and output modality information of the model.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;maxInputTokens&quot;:131072,&quot;maxOutputTokens&quot;:8192,&quot;maxTokens&quot;:131072,&quot;supportedInputModalities&quot;:[&quot;text&quot;,&quot;image&quot;],&quot;supportedOutputModalities&quot;:[&quot;text&quot;]}</p>
     */
    @NameInMap("meta")
    public CreateAiModelCardRequestMeta meta;

    /**
     * <p>The model name. The model name must be unique within the same AI gateway instance and model provider, and be up to 256 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("modelName")
    public String modelName;

    /**
     * <p>The identifier of the model provider. It must reference an existing model provider in the target AI gateway instance and be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen</p>
     */
    @NameInMap("modelProvider")
    public String modelProvider;

    public static CreateAiModelCardRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAiModelCardRequest self = new CreateAiModelCardRequest();
        return TeaModel.build(map, self);
    }

    public CreateAiModelCardRequest setAvailablePaths(java.util.List<CreateAiModelCardRequestAvailablePaths> availablePaths) {
        this.availablePaths = availablePaths;
        return this;
    }
    public java.util.List<CreateAiModelCardRequestAvailablePaths> getAvailablePaths() {
        return this.availablePaths;
    }

    public CreateAiModelCardRequest setCredit(CreateAiModelCardRequestCredit credit) {
        this.credit = credit;
        return this;
    }
    public CreateAiModelCardRequestCredit getCredit() {
        return this.credit;
    }

    public CreateAiModelCardRequest setFeatures(java.util.Map<String, ?> features) {
        this.features = features;
        return this;
    }
    public java.util.Map<String, ?> getFeatures() {
        return this.features;
    }

    public CreateAiModelCardRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public CreateAiModelCardRequest setMeta(CreateAiModelCardRequestMeta meta) {
        this.meta = meta;
        return this;
    }
    public CreateAiModelCardRequestMeta getMeta() {
        return this.meta;
    }

    public CreateAiModelCardRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public CreateAiModelCardRequest setModelProvider(String modelProvider) {
        this.modelProvider = modelProvider;
        return this;
    }
    public String getModelProvider() {
        return this.modelProvider;
    }

    public static class CreateAiModelCardRequestAvailablePaths extends TeaModel {
        /**
         * <p>The path. The model invocation path, which is up to 2,048 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The protocol type corresponding to the path, which is up to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenAICompatible</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateAiModelCardRequestAvailablePaths build(java.util.Map<String, ?> map) throws Exception {
            CreateAiModelCardRequestAvailablePaths self = new CreateAiModelCardRequestAvailablePaths();
            return TeaModel.build(map, self);
        }

        public CreateAiModelCardRequestAvailablePaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateAiModelCardRequestAvailablePaths setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateAiModelCardRequestCredit extends TeaModel {
        /**
         * <p>The cost of cache hit tokens, in Credits per million tokens. The value must be greater than or equal to 0. If this parameter is not specified, the default value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        @NameInMap("cacheCost")
        public Float cacheCost;

        /**
         * <p>The cost of input tokens, in Credits per million tokens. The value must be greater than or equal to 0. If this parameter is not specified, the default value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("inputCost")
        public Float inputCost;

        /**
         * <p>The cost of output tokens, in Credits per million tokens. The value must be greater than or equal to 0. If this parameter is not specified, the default value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("outputCost")
        public Float outputCost;

        /**
         * <p>The billing type. Currently, only fixed is supported. If this parameter is not specified, the default value is fixed.</p>
         * 
         * <strong>example:</strong>
         * <p>fixed</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateAiModelCardRequestCredit build(java.util.Map<String, ?> map) throws Exception {
            CreateAiModelCardRequestCredit self = new CreateAiModelCardRequestCredit();
            return TeaModel.build(map, self);
        }

        public CreateAiModelCardRequestCredit setCacheCost(Float cacheCost) {
            this.cacheCost = cacheCost;
            return this;
        }
        public Float getCacheCost() {
            return this.cacheCost;
        }

        public CreateAiModelCardRequestCredit setInputCost(Float inputCost) {
            this.inputCost = inputCost;
            return this;
        }
        public Float getInputCost() {
            return this.inputCost;
        }

        public CreateAiModelCardRequestCredit setOutputCost(Float outputCost) {
            this.outputCost = outputCost;
            return this;
        }
        public Float getOutputCost() {
            return this.outputCost;
        }

        public CreateAiModelCardRequestCredit setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateAiModelCardRequestMetaMediaMetering extends TeaModel {
        /**
         * <p>The display name of each metering metric. The key must be consistent with the metric name in dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pages&quot;:&quot;页数&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The custom usage extraction rules. Submit a JSON object and retain the original field names and nested structure of the rules. The strategy field specifies the reservation method. The dimensions field defines the actual usage as actual and the on-demand estimated usage as estimate based on metrics. For fixed reservation, use fixed_micros, in millionths of a Credit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;strategy&quot;:&quot;fixed&quot;,&quot;fixed_micros&quot;:1000000,&quot;dimensions&quot;:{&quot;pages&quot;:{&quot;actual&quot;:{&quot;op&quot;:&quot;count&quot;,&quot;path&quot;:&quot;output.pages&quot;}}}}</p>
         */
        @NameInMap("program")
        public java.util.Map<String, ?> program;

        /**
         * <p>The custom pricing tiers. Omit this parameter if no tiers are defined.</p>
         */
        @NameInMap("tiers")
        public java.util.List<String> tiers;

        /**
         * <p>The pricing unit of each metering metric. The key must be consistent with the metric name in dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pages&quot;:&quot;页&quot;}</p>
         */
        @NameInMap("units")
        public java.util.Map<String, String> units;

        public static CreateAiModelCardRequestMetaMediaMetering build(java.util.Map<String, ?> map) throws Exception {
            CreateAiModelCardRequestMetaMediaMetering self = new CreateAiModelCardRequestMetaMediaMetering();
            return TeaModel.build(map, self);
        }

        public CreateAiModelCardRequestMetaMediaMetering setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public CreateAiModelCardRequestMetaMediaMetering setProgram(java.util.Map<String, ?> program) {
            this.program = program;
            return this;
        }
        public java.util.Map<String, ?> getProgram() {
            return this.program;
        }

        public CreateAiModelCardRequestMetaMediaMetering setTiers(java.util.List<String> tiers) {
            this.tiers = tiers;
            return this;
        }
        public java.util.List<String> getTiers() {
            return this.tiers;
        }

        public CreateAiModelCardRequestMetaMediaMetering setUnits(java.util.Map<String, String> units) {
            this.units = units;
            return this;
        }
        public java.util.Map<String, String> getUnits() {
            return this.units;
        }

    }

    public static class CreateAiModelCardRequestMeta extends TeaModel {
        /**
         * <p>The maximum number of input tokens supported by the model. The value must be greater than or equal to 0.</p>
         * 
         * <strong>example:</strong>
         * <p>131072</p>
         */
        @NameInMap("maxInputTokens")
        public Long maxInputTokens;

        /**
         * <p>The maximum number of output tokens supported by the model. The value must be greater than or equal to 0.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("maxOutputTokens")
        public Long maxOutputTokens;

        /**
         * <p>The maximum total number of context tokens supported by the model. The value must be greater than or equal to 0.</p>
         * 
         * <strong>example:</strong>
         * <p>131072</p>
         */
        @NameInMap("maxTokens")
        public Long maxTokens;

        /**
         * <p>The custom metering rules for out-of-catalog models. Both mediaTemplate and usageWeights must be configured.</p>
         */
        @NameInMap("mediaMetering")
        public CreateAiModelCardRequestMetaMediaMetering mediaMetering;

        /**
         * <p>The standard model name of the same provider reused for out-of-catalog models. Use this parameter together with usageWeights. Omit this parameter for standard models.</p>
         * 
         * <strong>example:</strong>
         * <p>wan2.7-image-pro</p>
         */
        @NameInMap("mediaTemplate")
        public String mediaTemplate;

        /**
         * <p>The list of input modalities supported by the model. The list can contain up to 16 items, and each item cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;text&quot;,&quot;image&quot;]</p>
         */
        @NameInMap("supportedInputModalities")
        public java.util.List<String> supportedInputModalities;

        /**
         * <p>The list of output modalities supported by the model. The list can contain up to 16 items, and each item cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;text&quot;]</p>
         */
        @NameInMap("supportedOutputModalities")
        public java.util.List<String> supportedOutputModalities;

        /**
         * <p>The itemized unit prices. The key is the metric name or &quot;metric name:tier&quot;, and the value is an integer from 0 to 1,000,000,000,000, in millionths of a Credit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;output_images&quot;:500000}</p>
         */
        @NameInMap("usageWeights")
        public java.util.Map<String, Long> usageWeights;

        public static CreateAiModelCardRequestMeta build(java.util.Map<String, ?> map) throws Exception {
            CreateAiModelCardRequestMeta self = new CreateAiModelCardRequestMeta();
            return TeaModel.build(map, self);
        }

        public CreateAiModelCardRequestMeta setMaxInputTokens(Long maxInputTokens) {
            this.maxInputTokens = maxInputTokens;
            return this;
        }
        public Long getMaxInputTokens() {
            return this.maxInputTokens;
        }

        public CreateAiModelCardRequestMeta setMaxOutputTokens(Long maxOutputTokens) {
            this.maxOutputTokens = maxOutputTokens;
            return this;
        }
        public Long getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        public CreateAiModelCardRequestMeta setMaxTokens(Long maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Long getMaxTokens() {
            return this.maxTokens;
        }

        public CreateAiModelCardRequestMeta setMediaMetering(CreateAiModelCardRequestMetaMediaMetering mediaMetering) {
            this.mediaMetering = mediaMetering;
            return this;
        }
        public CreateAiModelCardRequestMetaMediaMetering getMediaMetering() {
            return this.mediaMetering;
        }

        public CreateAiModelCardRequestMeta setMediaTemplate(String mediaTemplate) {
            this.mediaTemplate = mediaTemplate;
            return this;
        }
        public String getMediaTemplate() {
            return this.mediaTemplate;
        }

        public CreateAiModelCardRequestMeta setSupportedInputModalities(java.util.List<String> supportedInputModalities) {
            this.supportedInputModalities = supportedInputModalities;
            return this;
        }
        public java.util.List<String> getSupportedInputModalities() {
            return this.supportedInputModalities;
        }

        public CreateAiModelCardRequestMeta setSupportedOutputModalities(java.util.List<String> supportedOutputModalities) {
            this.supportedOutputModalities = supportedOutputModalities;
            return this;
        }
        public java.util.List<String> getSupportedOutputModalities() {
            return this.supportedOutputModalities;
        }

        public CreateAiModelCardRequestMeta setUsageWeights(java.util.Map<String, Long> usageWeights) {
            this.usageWeights = usageWeights;
            return this;
        }
        public java.util.Map<String, Long> getUsageWeights() {
            return this.usageWeights;
        }

    }

}
