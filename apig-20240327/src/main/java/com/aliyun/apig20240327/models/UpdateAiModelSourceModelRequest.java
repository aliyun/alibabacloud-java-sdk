// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateAiModelSourceModelRequest extends TeaModel {
    /**
     * <p>The protocols and invocation paths supported by the model.</p>
     */
    @NameInMap("availablePaths")
    public java.util.List<UpdateAiModelSourceModelRequestAvailablePaths> availablePaths;

    /**
     * <p>The credit pricing configuration for the model.</p>
     */
    @NameInMap("credit")
    public UpdateAiModelSourceModelRequestCredit credit;

    /**
     * <p>The endpoint declaration version. If omitted or set to 1, the original rules are used. If set to 2, the confirmed invocation method is used.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("endpointSchemaVersion")
    public Integer endpointSchemaVersion;

    /**
     * <p>The confirmation basis returned in the preview after binding the model source. Submit this together with the complete endpoint list when using the new declaration version.</p>
     * 
     * <strong>example:</strong>
     * <p>c3a9ef417bd28e6081f502db7a3649eaf2b804cd93a16f7e48d5b03cb7926ef1</p>
     */
    @NameInMap("expectedEndpointBasis")
    public String expectedEndpointBasis;

    /**
     * <p>The expected object version. Use the version returned by the most recent query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("expectedVersion")
    public Long expectedVersion;

    /**
     * <p>The set of capabilities declared by the model. The key is the capability name, and the value indicates whether the capability is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;nativeStreaming&quot;:true}</p>
     */
    @NameInMap("features")
    public java.util.Map<String, ?> features;

    /**
     * <p>The token limits and input and output modality information of the model.</p>
     */
    @NameInMap("meta")
    public UpdateAiModelSourceModelRequestMeta meta;

    /**
     * <p>The actual model name used by the upstream service.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("modelName")
    public String modelName;

    public static UpdateAiModelSourceModelRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAiModelSourceModelRequest self = new UpdateAiModelSourceModelRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAiModelSourceModelRequest setAvailablePaths(java.util.List<UpdateAiModelSourceModelRequestAvailablePaths> availablePaths) {
        this.availablePaths = availablePaths;
        return this;
    }
    public java.util.List<UpdateAiModelSourceModelRequestAvailablePaths> getAvailablePaths() {
        return this.availablePaths;
    }

    public UpdateAiModelSourceModelRequest setCredit(UpdateAiModelSourceModelRequestCredit credit) {
        this.credit = credit;
        return this;
    }
    public UpdateAiModelSourceModelRequestCredit getCredit() {
        return this.credit;
    }

    public UpdateAiModelSourceModelRequest setEndpointSchemaVersion(Integer endpointSchemaVersion) {
        this.endpointSchemaVersion = endpointSchemaVersion;
        return this;
    }
    public Integer getEndpointSchemaVersion() {
        return this.endpointSchemaVersion;
    }

    public UpdateAiModelSourceModelRequest setExpectedEndpointBasis(String expectedEndpointBasis) {
        this.expectedEndpointBasis = expectedEndpointBasis;
        return this;
    }
    public String getExpectedEndpointBasis() {
        return this.expectedEndpointBasis;
    }

    public UpdateAiModelSourceModelRequest setExpectedVersion(Long expectedVersion) {
        this.expectedVersion = expectedVersion;
        return this;
    }
    public Long getExpectedVersion() {
        return this.expectedVersion;
    }

    public UpdateAiModelSourceModelRequest setFeatures(java.util.Map<String, ?> features) {
        this.features = features;
        return this;
    }
    public java.util.Map<String, ?> getFeatures() {
        return this.features;
    }

    public UpdateAiModelSourceModelRequest setMeta(UpdateAiModelSourceModelRequestMeta meta) {
        this.meta = meta;
        return this;
    }
    public UpdateAiModelSourceModelRequestMeta getMeta() {
        return this.meta;
    }

    public UpdateAiModelSourceModelRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public static class UpdateAiModelSourceModelRequestAvailablePaths extends TeaModel {
        /**
         * <p>Specify /v1/chat/completions only when converting to the new Messages format.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("convertTo")
        public String convertTo;

        /**
         * <p>The invocation path of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The protocol type used by the invocation path.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenAI/v1</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateAiModelSourceModelRequestAvailablePaths build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelSourceModelRequestAvailablePaths self = new UpdateAiModelSourceModelRequestAvailablePaths();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelSourceModelRequestAvailablePaths setConvertTo(String convertTo) {
            this.convertTo = convertTo;
            return this;
        }
        public String getConvertTo() {
            return this.convertTo;
        }

        public UpdateAiModelSourceModelRequestAvailablePaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateAiModelSourceModelRequestAvailablePaths setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateAiModelSourceModelRequestCredit extends TeaModel {
        /**
         * <p>The number of credits per million cached input tokens. This must be a non-negative number. A value of 0 indicates that the cached input is free of charge.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        @NameInMap("cacheCost")
        public Float cacheCost;

        /**
         * <p>The number of credits per million input tokens. This must be a non-negative number. A value of 0 indicates that the input is free of charge.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("inputCost")
        public Float inputCost;

        /**
         * <p>The number of credits per million output tokens. This must be a non-negative number. A value of 0 indicates that the output is free of charge.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("outputCost")
        public Float outputCost;

        /**
         * <p>The pricing method. Valid values: fixed (fixed credit pricing).</p>
         * 
         * <strong>example:</strong>
         * <p>fixed</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateAiModelSourceModelRequestCredit build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelSourceModelRequestCredit self = new UpdateAiModelSourceModelRequestCredit();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelSourceModelRequestCredit setCacheCost(Float cacheCost) {
            this.cacheCost = cacheCost;
            return this;
        }
        public Float getCacheCost() {
            return this.cacheCost;
        }

        public UpdateAiModelSourceModelRequestCredit setInputCost(Float inputCost) {
            this.inputCost = inputCost;
            return this;
        }
        public Float getInputCost() {
            return this.inputCost;
        }

        public UpdateAiModelSourceModelRequestCredit setOutputCost(Float outputCost) {
            this.outputCost = outputCost;
            return this;
        }
        public Float getOutputCost() {
            return this.outputCost;
        }

        public UpdateAiModelSourceModelRequestCredit setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateAiModelSourceModelRequestMetaMediaMetering extends TeaModel {
        /**
         * <p>The display name for each metering metric. The key must match the metric name in dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pages&quot;:&quot;页数&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>Submit a JSON object and retain the original field names and nested structure of the rules. strategy specifies the reservation method. dimensions defines the actual usage actual and the on-demand estimated usage estimate by metric. For fixed reservation, use fixed_micros, in millionths of a credit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;strategy&quot;:&quot;fixed&quot;,&quot;fixed_micros&quot;:1000000,&quot;dimensions&quot;:{&quot;pages&quot;:{&quot;actual&quot;:{&quot;op&quot;:&quot;count&quot;,&quot;path&quot;:&quot;output.pages&quot;}}}}</p>
         */
        @NameInMap("program")
        public java.util.Map<String, ?> program;

        /**
         * <p>The custom pricing tiers. Omit this if there are no tiers.</p>
         */
        @NameInMap("tiers")
        public java.util.List<String> tiers;

        /**
         * <p>The pricing unit for each metering metric. The key must match the metric name in dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pages&quot;:&quot;页&quot;}</p>
         */
        @NameInMap("units")
        public java.util.Map<String, String> units;

        public static UpdateAiModelSourceModelRequestMetaMediaMetering build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelSourceModelRequestMetaMediaMetering self = new UpdateAiModelSourceModelRequestMetaMediaMetering();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelSourceModelRequestMetaMediaMetering setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public UpdateAiModelSourceModelRequestMetaMediaMetering setProgram(java.util.Map<String, ?> program) {
            this.program = program;
            return this;
        }
        public java.util.Map<String, ?> getProgram() {
            return this.program;
        }

        public UpdateAiModelSourceModelRequestMetaMediaMetering setTiers(java.util.List<String> tiers) {
            this.tiers = tiers;
            return this;
        }
        public java.util.List<String> getTiers() {
            return this.tiers;
        }

        public UpdateAiModelSourceModelRequestMetaMediaMetering setUnits(java.util.Map<String, String> units) {
            this.units = units;
            return this;
        }
        public java.util.Map<String, String> getUnits() {
            return this.units;
        }

    }

    public static class UpdateAiModelSourceModelRequestMeta extends TeaModel {
        /**
         * <p>The maximum number of input tokens supported by the model.</p>
         * 
         * <strong>example:</strong>
         * <p>32768</p>
         */
        @NameInMap("maxInputTokens")
        public Long maxInputTokens;

        /**
         * <p>The maximum number of output tokens supported by the model.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("maxOutputTokens")
        public Long maxOutputTokens;

        /**
         * <p>The maximum number of context tokens supported by the model.</p>
         * 
         * <strong>example:</strong>
         * <p>40960</p>
         */
        @NameInMap("maxTokens")
        public Long maxTokens;

        /**
         * <p>The custom metering rules for out-of-catalog models. Both mediaTemplate and usageWeights must be configured.</p>
         */
        @NameInMap("mediaMetering")
        public UpdateAiModelSourceModelRequestMetaMediaMetering mediaMetering;

        /**
         * <p>The standard model name from the same provider reused for out-of-catalog models. Use this together with usageWeights. Omit this for standard models.</p>
         * 
         * <strong>example:</strong>
         * <p>wan2.7-image-pro</p>
         */
        @NameInMap("mediaTemplate")
        public String mediaTemplate;

        /**
         * <p>The input modalities supported by the model.</p>
         */
        @NameInMap("supportedInputModalities")
        public java.util.List<String> supportedInputModalities;

        /**
         * <p>The output modalities supported by the model.</p>
         */
        @NameInMap("supportedOutputModalities")
        public java.util.List<String> supportedOutputModalities;

        /**
         * <p>The itemized unit prices. The key is the metric name or &quot;metric name:tier&quot;, and the value is an integer from 0 to 1000000000000, in millionths of a credit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;output_images&quot;:500000}</p>
         */
        @NameInMap("usageWeights")
        public java.util.Map<String, Long> usageWeights;

        public static UpdateAiModelSourceModelRequestMeta build(java.util.Map<String, ?> map) throws Exception {
            UpdateAiModelSourceModelRequestMeta self = new UpdateAiModelSourceModelRequestMeta();
            return TeaModel.build(map, self);
        }

        public UpdateAiModelSourceModelRequestMeta setMaxInputTokens(Long maxInputTokens) {
            this.maxInputTokens = maxInputTokens;
            return this;
        }
        public Long getMaxInputTokens() {
            return this.maxInputTokens;
        }

        public UpdateAiModelSourceModelRequestMeta setMaxOutputTokens(Long maxOutputTokens) {
            this.maxOutputTokens = maxOutputTokens;
            return this;
        }
        public Long getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        public UpdateAiModelSourceModelRequestMeta setMaxTokens(Long maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Long getMaxTokens() {
            return this.maxTokens;
        }

        public UpdateAiModelSourceModelRequestMeta setMediaMetering(UpdateAiModelSourceModelRequestMetaMediaMetering mediaMetering) {
            this.mediaMetering = mediaMetering;
            return this;
        }
        public UpdateAiModelSourceModelRequestMetaMediaMetering getMediaMetering() {
            return this.mediaMetering;
        }

        public UpdateAiModelSourceModelRequestMeta setMediaTemplate(String mediaTemplate) {
            this.mediaTemplate = mediaTemplate;
            return this;
        }
        public String getMediaTemplate() {
            return this.mediaTemplate;
        }

        public UpdateAiModelSourceModelRequestMeta setSupportedInputModalities(java.util.List<String> supportedInputModalities) {
            this.supportedInputModalities = supportedInputModalities;
            return this;
        }
        public java.util.List<String> getSupportedInputModalities() {
            return this.supportedInputModalities;
        }

        public UpdateAiModelSourceModelRequestMeta setSupportedOutputModalities(java.util.List<String> supportedOutputModalities) {
            this.supportedOutputModalities = supportedOutputModalities;
            return this;
        }
        public java.util.List<String> getSupportedOutputModalities() {
            return this.supportedOutputModalities;
        }

        public UpdateAiModelSourceModelRequestMeta setUsageWeights(java.util.Map<String, Long> usageWeights) {
            this.usageWeights = usageWeights;
            return this;
        }
        public java.util.Map<String, Long> getUsageWeights() {
            return this.usageWeights;
        }

    }

}
