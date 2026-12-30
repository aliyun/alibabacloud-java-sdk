// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateAiModelCardRequest extends TeaModel {
    /**
     * <p>The list of invocation paths supported by the model. Each item must include both path and type. The entire list is overwritten during an update.</p>
     */
    @NameInMap("availablePaths")
    public java.util.List<UpdateAiModelCardRequestAvailablePaths> availablePaths;

    /**
     * <p>The credit billing information of the model. Currently, only the fixed type is supported, and the billing unit is credits per million tokens. If not specified, all fees default to 0.</p>
     */
    @NameInMap("credit")
    public UpdateAiModelCardRequestCredit credit;

    /**
     * <p>The model capability switches. The keys must be the names of model capabilities supported by the API gateway, and the values are Boolean.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;functionCalling&quot;:true,&quot;toolChoice&quot;:true,&quot;promptCaching&quot;:false}</p>
     */
    @NameInMap("features")
    public java.util.Map<String, ?> features;

    /**
     * <p>The token limits and input and output modality information of the model.</p>
     */
    @NameInMap("meta")
    public UpdateAiModelCardRequestMeta meta;

    /**
     * <p>The model name. It must be unique within the same AI gateway instance and model provider, and be up to 256 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("modelName")
    public String modelName;

    /**
     * <p>The model provider identifier. It must reference an existing model provider in the target AI gateway instance and be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen</p>
     */
    @NameInMap("modelProvider")
    public String modelProvider;

    public static UpdateAiModelCardRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAiModelCardRequest self = new UpdateAiModelCardRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAiModelCardRequest setAvailablePaths(java.util.List<UpdateAiModelCardRequestAvailablePaths> availablePaths) {
        this.availablePaths = availablePaths;
        return this;
    }
    public java.util.List<UpdateAiModelCardRequestAvailablePaths> getAvailablePaths() {
        return this.availablePaths;
    }

    public UpdateAiModelCardRequest setCredit(UpdateAiModelCardRequestCredit credit) {
        this.credit = credit;
        return this;
    }
    public UpdateAiModelCardRequestCredit getCredit() {
        return this.credit;
    }

    public UpdateAiModelCardRequest setFeatures(java.util.Map<String, ?> features) {
        this.features = features;
        return this;
    }
    public java.util.Map<String, ?> getFeatures() {
        return this.features;
    }

    public UpdateAiModelCardRequest setMeta(UpdateAiModelCardRequestMeta meta) {
        this.meta = meta;
        return this;
    }
    public UpdateAiModelCardRequestMeta getMeta() {
        return this.meta;
    }

    public UpdateAiModelCardRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public UpdateAiModelCardRequest setModelProvider(String modelProvider) {
        this.modelProvider = modelProvider;
        return this;
    }
    public String getModelProvider() {
        return this.modelProvider;
    }

    public static class UpdateAiModelCardRequestAvailablePaths extends TeaModel {
        /**
         * <p>The model invocation path, up to 2,048 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The protocol type corresponding to the path, up to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenAICompatible</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateAiModelCardRequestAvailablePaths build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelCardRequestAvailablePaths self = new UpdateAiModelCardRequestAvailablePaths();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelCardRequestAvailablePaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateAiModelCardRequestAvailablePaths setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateAiModelCardRequestCredit extends TeaModel {
        /**
         * <p>The cache hit token fee, in credits per million tokens. The value must be greater than or equal to 0. If not specified, the default value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        @NameInMap("cacheCost")
        public Float cacheCost;

        /**
         * <p>The input token fee, in credits per million tokens. The value must be greater than or equal to 0. If not specified, the default value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("inputCost")
        public Float inputCost;

        /**
         * <p>The output token fee, in credits per million tokens. The value must be greater than or equal to 0. If not specified, the default value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("outputCost")
        public Float outputCost;

        /**
         * <p>The billing type. Currently, only fixed is supported. If not specified, the default value is fixed.</p>
         * 
         * <strong>example:</strong>
         * <p>fixed</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateAiModelCardRequestCredit build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelCardRequestCredit self = new UpdateAiModelCardRequestCredit();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelCardRequestCredit setCacheCost(Float cacheCost) {
            this.cacheCost = cacheCost;
            return this;
        }
        public Float getCacheCost() {
            return this.cacheCost;
        }

        public UpdateAiModelCardRequestCredit setInputCost(Float inputCost) {
            this.inputCost = inputCost;
            return this;
        }
        public Float getInputCost() {
            return this.inputCost;
        }

        public UpdateAiModelCardRequestCredit setOutputCost(Float outputCost) {
            this.outputCost = outputCost;
            return this;
        }
        public Float getOutputCost() {
            return this.outputCost;
        }

        public UpdateAiModelCardRequestCredit setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateAiModelCardRequestMetaMediaMetering extends TeaModel {
        /**
         * <p>The display name of each metering metric. The keys must match the metric names in dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pages&quot;:&quot;页数&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The JSON object submitted to retain the original field names and nested structure of the rules. strategy specifies the reservation method, and dimensions defines the actual usage actual and the on-demand estimated usage estimate by metric. For fixed reservation, use fixed_micros, in millionths of a credit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;strategy&quot;:&quot;fixed&quot;,&quot;fixed_micros&quot;:1000000,&quot;dimensions&quot;:{&quot;pages&quot;:{&quot;actual&quot;:{&quot;op&quot;:&quot;count&quot;,&quot;path&quot;:&quot;output.pages&quot;}}}}</p>
         */
        @NameInMap("program")
        public java.util.Map<String, ?> program;

        /**
         * <p>The custom pricing tiers. Omit this field if no tiers are used.</p>
         */
        @NameInMap("tiers")
        public java.util.List<String> tiers;

        /**
         * <p>The billing unit of each metering metric. The keys must match the metric names in dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pages&quot;:&quot;页&quot;}</p>
         */
        @NameInMap("units")
        public java.util.Map<String, String> units;

        public static UpdateAiModelCardRequestMetaMediaMetering build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelCardRequestMetaMediaMetering self = new UpdateAiModelCardRequestMetaMediaMetering();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelCardRequestMetaMediaMetering setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public UpdateAiModelCardRequestMetaMediaMetering setProgram(java.util.Map<String, ?> program) {
            this.program = program;
            return this;
        }
        public java.util.Map<String, ?> getProgram() {
            return this.program;
        }

        public UpdateAiModelCardRequestMetaMediaMetering setTiers(java.util.List<String> tiers) {
            this.tiers = tiers;
            return this;
        }
        public java.util.List<String> getTiers() {
            return this.tiers;
        }

        public UpdateAiModelCardRequestMetaMediaMetering setUnits(java.util.Map<String, String> units) {
            this.units = units;
            return this;
        }
        public java.util.Map<String, String> getUnits() {
            return this.units;
        }

    }

    public static class UpdateAiModelCardRequestMeta extends TeaModel {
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
        public UpdateAiModelCardRequestMetaMediaMetering mediaMetering;

        /**
         * <p>The standard model name from the same provider reused for out-of-catalog models. Use it together with usageWeights. Omit this field for standard models.</p>
         * 
         * <strong>example:</strong>
         * <p>wan2.7-image-pro</p>
         */
        @NameInMap("mediaTemplate")
        public String mediaTemplate;

        /**
         * <p>The list of input modalities supported by the model. It can contain up to 16 items, and each item cannot be empty.</p>
         */
        @NameInMap("supportedInputModalities")
        public java.util.List<String> supportedInputModalities;

        /**
         * <p>The list of output modalities supported by the model. It can contain up to 16 items, and each item cannot be empty.</p>
         */
        @NameInMap("supportedOutputModalities")
        public java.util.List<String> supportedOutputModalities;

        /**
         * <p>The itemized unit prices. The key is the metric name or metric name:tier, and the value is an integer from 0 to 1000000000000, in millionths of a credit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;output_images&quot;:500000}</p>
         */
        @NameInMap("usageWeights")
        public java.util.Map<String, Long> usageWeights;

        public static UpdateAiModelCardRequestMeta build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelCardRequestMeta self = new UpdateAiModelCardRequestMeta();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelCardRequestMeta setMaxInputTokens(Long maxInputTokens) {
            this.maxInputTokens = maxInputTokens;
            return this;
        }
        public Long getMaxInputTokens() {
            return this.maxInputTokens;
        }

        public UpdateAiModelCardRequestMeta setMaxOutputTokens(Long maxOutputTokens) {
            this.maxOutputTokens = maxOutputTokens;
            return this;
        }
        public Long getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        public UpdateAiModelCardRequestMeta setMaxTokens(Long maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Long getMaxTokens() {
            return this.maxTokens;
        }

        public UpdateAiModelCardRequestMeta setMediaMetering(UpdateAiModelCardRequestMetaMediaMetering mediaMetering) {
            this.mediaMetering = mediaMetering;
            return this;
        }
        public UpdateAiModelCardRequestMetaMediaMetering getMediaMetering() {
            return this.mediaMetering;
        }

        public UpdateAiModelCardRequestMeta setMediaTemplate(String mediaTemplate) {
            this.mediaTemplate = mediaTemplate;
            return this;
        }
        public String getMediaTemplate() {
            return this.mediaTemplate;
        }

        public UpdateAiModelCardRequestMeta setSupportedInputModalities(java.util.List<String> supportedInputModalities) {
            this.supportedInputModalities = supportedInputModalities;
            return this;
        }
        public java.util.List<String> getSupportedInputModalities() {
            return this.supportedInputModalities;
        }

        public UpdateAiModelCardRequestMeta setSupportedOutputModalities(java.util.List<String> supportedOutputModalities) {
            this.supportedOutputModalities = supportedOutputModalities;
            return this;
        }
        public java.util.List<String> getSupportedOutputModalities() {
            return this.supportedOutputModalities;
        }

        public UpdateAiModelCardRequestMeta setUsageWeights(java.util.Map<String, Long> usageWeights) {
            this.usageWeights = usageWeights;
            return this;
        }
        public java.util.Map<String, Long> getUsageWeights() {
            return this.usageWeights;
        }

    }

}
