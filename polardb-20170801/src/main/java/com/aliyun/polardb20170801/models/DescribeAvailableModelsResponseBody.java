// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeAvailableModelsResponseBody extends TeaModel {
    /**
     * <p>The database engine.</p>
     * 
     * <strong>example:</strong>
     * <p>polardb_ai</p>
     */
    @NameInMap("Engine")
    public String engine;

    /**
     * <p>The DPI engine version.</p>
     * 
     * <strong>example:</strong>
     * <p>3.0</p>
     */
    @NameInMap("EngineVersion")
    public String engineVersion;

    /**
     * <p>The list of models.</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeAvailableModelsResponseBodyItems> items;

    /**
     * <p>The model type corresponding to the request.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>3AA69096-757C-4647-B36C-29EBC2******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The model fine-tuning architecture.</p>
     * 
     * <strong>example:</strong>
     * <p>swift</p>
     */
    @NameInMap("TuneArch")
    public String tuneArch;

    public static DescribeAvailableModelsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAvailableModelsResponseBody self = new DescribeAvailableModelsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAvailableModelsResponseBody setEngine(String engine) {
        this.engine = engine;
        return this;
    }
    public String getEngine() {
        return this.engine;
    }

    public DescribeAvailableModelsResponseBody setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }
    public String getEngineVersion() {
        return this.engineVersion;
    }

    public DescribeAvailableModelsResponseBody setItems(java.util.List<DescribeAvailableModelsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeAvailableModelsResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeAvailableModelsResponseBody setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public DescribeAvailableModelsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAvailableModelsResponseBody setTuneArch(String tuneArch) {
        this.tuneArch = tuneArch;
        return this;
    }
    public String getTuneArch() {
        return this.tuneArch;
    }

    public static class DescribeAvailableModelsResponseBodyItemsGpuRequired extends TeaModel {
        /**
         * <p>The minimum number of GPU cards.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("GpuMinCount")
        public String gpuMinCount;

        /**
         * <p>The GPU card type.</p>
         * 
         * <strong>example:</strong>
         * <p>NVIDIA A10</p>
         */
        @NameInMap("GpuModel")
        public String gpuModel;

        public static DescribeAvailableModelsResponseBodyItemsGpuRequired build(java.util.Map<String, ?> map) throws Exception {
            DescribeAvailableModelsResponseBodyItemsGpuRequired self = new DescribeAvailableModelsResponseBodyItemsGpuRequired();
            return TeaModel.build(map, self);
        }

        public DescribeAvailableModelsResponseBodyItemsGpuRequired setGpuMinCount(String gpuMinCount) {
            this.gpuMinCount = gpuMinCount;
            return this;
        }
        public String getGpuMinCount() {
            return this.gpuMinCount;
        }

        public DescribeAvailableModelsResponseBodyItemsGpuRequired setGpuModel(String gpuModel) {
            this.gpuModel = gpuModel;
            return this;
        }
        public String getGpuModel() {
            return this.gpuModel;
        }

    }

    public static class DescribeAvailableModelsResponseBodyItems extends TeaModel {
        /**
         * <p>The registered foundation model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.6-plus</p>
         */
        @NameInMap("BaseModelName")
        public String baseModelName;

        /**
         * <p>The preview of the full startup command for the default deployment configuration of the model. After selecting the specification and engine, use the corresponding CommandPreview in DescribeModelClassList.</p>
         * 
         * <strong>example:</strong>
         * <p>vllm serve /model/Qwen3-32B --tensor-parallel-size 4 --port 5000</p>
         */
        @NameInMap("CommandPreview")
        public String commandPreview;

        /**
         * <p>The container startup environment variables of the custom model registration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;HF_HOME&quot;:&quot;/cache/hf&quot;}</p>
         */
        @NameInMap("ContainerEnv")
        public java.util.Map<String, String> containerEnv;

        /**
         * <p>The source image address registered by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/customer/model:v1</p>
         */
        @NameInMap("CustomImageSource")
        public String customImageSource;

        /**
         * <p>The registration key of the custom model.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        @NameInMap("CustomModelName")
        public String customModelName;

        /**
         * <p>The name of the source OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>model-bucket</p>
         */
        @NameInMap("CustomOssBucketName")
        public String customOssBucketName;

        /**
         * <p>The path in the source OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>/models</p>
         */
        @NameInMap("CustomOssBucketPath")
        public String customOssBucketPath;

        /**
         * <p>The deployment specification of the custom model registration.</p>
         * 
         * <strong>example:</strong>
         * <p>polardb.gpu.gn8is.4xlarge</p>
         */
        @NameInMap("DBInstanceClass")
        public String DBInstanceClass;

        /**
         * <p>The default input range code returned by the model catalog. Do not infer this value.</p>
         * 
         * <strong>example:</strong>
         * <p>32k</p>
         */
        @NameInMap("DefaultModelInputRange")
        public String defaultModelInputRange;

        /**
         * <p>The direct startup command of the custom model registration.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        @NameInMap("DirectCommand")
        public String directCommand;

        /**
         * <p>The display name of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>My Qwen3 32B</p>
         */
        @NameInMap("DisplayModelName")
        public String displayModelName;

        /**
         * <p>The last modification time of the registration.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-07 20:57:20</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The supported GPU card types.</p>
         */
        @NameInMap("GpuRequired")
        public java.util.List<DescribeAvailableModelsResponseBodyItemsGpuRequired> gpuRequired;

        /**
         * <p>The image import status. Valid values: Importing, Available, and Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        @NameInMap("ImageImportStatus")
        public String imageImportStatus;

        /**
         * <p>The image address of the model service registered by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/customer/model:v1</p>
         */
        @NameInMap("ImageName")
        public String imageName;

        /**
         * <p>The inference engine of the custom model registration.</p>
         * 
         * <strong>example:</strong>
         * <p>vllm</p>
         */
        @NameInMap("InferenceEngine")
        public String inferenceEngine;

        /**
         * <p>The minimum CPU.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("MinimumCpu")
        public Long minimumCpu;

        /**
         * <p>The minimum memory.</p>
         * 
         * <strong>example:</strong>
         * <p>16384</p>
         */
        @NameInMap("MinimumMemory")
        public Long minimumMemory;

        /**
         * <p>The registration ID of the custom model.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The full list of input range codes returned by the model catalog.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;32k&quot;,&quot;128k&quot;]</p>
         */
        @NameInMap("ModelInputRanges")
        public java.util.List<String> modelInputRanges;

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B-GPTQ-Int4</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The startup parameters of the custom model registration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;--max-model-len&quot;:&quot;32768&quot;}</p>
         */
        @NameInMap("ModelParams")
        public java.util.Map<String, String> modelParams;

        /**
         * <p>The model series.</p>
         * 
         * <strong>example:</strong>
         * <p>BERT</p>
         */
        @NameInMap("ModelSeries")
        public String modelSeries;

        /**
         * <p>The model billing specification, which may differ from the deployed model name.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-32b</p>
         */
        @NameInMap("ModelSpec")
        public String modelSpec;

        /**
         * <p>The model type.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The OSS path of the custom model.</p>
         * 
         * <strong>example:</strong>
         * <p>/my-model-bucket/models</p>
         */
        @NameInMap("OssPath")
        public String ossPath;

        /**
         * <p>The ID of the AI cache instance for the PFS source.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs-example</p>
         */
        @NameInMap("PfsInstanceId")
        public String pfsInstanceId;

        /**
         * <p>The absolute weight directory for the PFS source.</p>
         * 
         * <strong>example:</strong>
         * <p>/weights/my-qwen</p>
         */
        @NameInMap("PfsPath")
        public String pfsPath;

        /**
         * <p>The model name in the public weight directory.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.6-plus</p>
         */
        @NameInMap("PublicWeightId")
        public String publicWeightId;

        /**
         * <p>The registered storage region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The registration version fingerprint of the model-level configuration. Pass this value as is to ExpectedRegistrationVersion when modifying the model-level configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>dd606c9aabc677d318dcd242e17418bd</p>
         */
        @NameInMap("RegistrationVersion")
        public String registrationVersion;

        /**
         * <p>The weight source. Valid values: oss, pfs, and public.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The supported GPU models.</p>
         */
        @NameInMap("SupportedGpuModels")
        public java.util.List<String> supportedGpuModels;

        /**
         * <p>The model fine-tuning architecture.</p>
         * 
         * <strong>example:</strong>
         * <p>swift</p>
         */
        @NameInMap("TuneArch")
        public String tuneArch;

        public static DescribeAvailableModelsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeAvailableModelsResponseBodyItems self = new DescribeAvailableModelsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeAvailableModelsResponseBodyItems setBaseModelName(String baseModelName) {
            this.baseModelName = baseModelName;
            return this;
        }
        public String getBaseModelName() {
            return this.baseModelName;
        }

        public DescribeAvailableModelsResponseBodyItems setCommandPreview(String commandPreview) {
            this.commandPreview = commandPreview;
            return this;
        }
        public String getCommandPreview() {
            return this.commandPreview;
        }

        public DescribeAvailableModelsResponseBodyItems setContainerEnv(java.util.Map<String, String> containerEnv) {
            this.containerEnv = containerEnv;
            return this;
        }
        public java.util.Map<String, String> getContainerEnv() {
            return this.containerEnv;
        }

        public DescribeAvailableModelsResponseBodyItems setCustomImageSource(String customImageSource) {
            this.customImageSource = customImageSource;
            return this;
        }
        public String getCustomImageSource() {
            return this.customImageSource;
        }

        public DescribeAvailableModelsResponseBodyItems setCustomModelName(String customModelName) {
            this.customModelName = customModelName;
            return this;
        }
        public String getCustomModelName() {
            return this.customModelName;
        }

        public DescribeAvailableModelsResponseBodyItems setCustomOssBucketName(String customOssBucketName) {
            this.customOssBucketName = customOssBucketName;
            return this;
        }
        public String getCustomOssBucketName() {
            return this.customOssBucketName;
        }

        public DescribeAvailableModelsResponseBodyItems setCustomOssBucketPath(String customOssBucketPath) {
            this.customOssBucketPath = customOssBucketPath;
            return this;
        }
        public String getCustomOssBucketPath() {
            return this.customOssBucketPath;
        }

        public DescribeAvailableModelsResponseBodyItems setDBInstanceClass(String DBInstanceClass) {
            this.DBInstanceClass = DBInstanceClass;
            return this;
        }
        public String getDBInstanceClass() {
            return this.DBInstanceClass;
        }

        public DescribeAvailableModelsResponseBodyItems setDefaultModelInputRange(String defaultModelInputRange) {
            this.defaultModelInputRange = defaultModelInputRange;
            return this;
        }
        public String getDefaultModelInputRange() {
            return this.defaultModelInputRange;
        }

        public DescribeAvailableModelsResponseBodyItems setDirectCommand(String directCommand) {
            this.directCommand = directCommand;
            return this;
        }
        public String getDirectCommand() {
            return this.directCommand;
        }

        public DescribeAvailableModelsResponseBodyItems setDisplayModelName(String displayModelName) {
            this.displayModelName = displayModelName;
            return this;
        }
        public String getDisplayModelName() {
            return this.displayModelName;
        }

        public DescribeAvailableModelsResponseBodyItems setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public DescribeAvailableModelsResponseBodyItems setGpuRequired(java.util.List<DescribeAvailableModelsResponseBodyItemsGpuRequired> gpuRequired) {
            this.gpuRequired = gpuRequired;
            return this;
        }
        public java.util.List<DescribeAvailableModelsResponseBodyItemsGpuRequired> getGpuRequired() {
            return this.gpuRequired;
        }

        public DescribeAvailableModelsResponseBodyItems setImageImportStatus(String imageImportStatus) {
            this.imageImportStatus = imageImportStatus;
            return this;
        }
        public String getImageImportStatus() {
            return this.imageImportStatus;
        }

        public DescribeAvailableModelsResponseBodyItems setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public DescribeAvailableModelsResponseBodyItems setInferenceEngine(String inferenceEngine) {
            this.inferenceEngine = inferenceEngine;
            return this;
        }
        public String getInferenceEngine() {
            return this.inferenceEngine;
        }

        public DescribeAvailableModelsResponseBodyItems setMinimumCpu(Long minimumCpu) {
            this.minimumCpu = minimumCpu;
            return this;
        }
        public Long getMinimumCpu() {
            return this.minimumCpu;
        }

        public DescribeAvailableModelsResponseBodyItems setMinimumMemory(Long minimumMemory) {
            this.minimumMemory = minimumMemory;
            return this;
        }
        public Long getMinimumMemory() {
            return this.minimumMemory;
        }

        public DescribeAvailableModelsResponseBodyItems setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public DescribeAvailableModelsResponseBodyItems setModelInputRanges(java.util.List<String> modelInputRanges) {
            this.modelInputRanges = modelInputRanges;
            return this;
        }
        public java.util.List<String> getModelInputRanges() {
            return this.modelInputRanges;
        }

        public DescribeAvailableModelsResponseBodyItems setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public DescribeAvailableModelsResponseBodyItems setModelParams(java.util.Map<String, String> modelParams) {
            this.modelParams = modelParams;
            return this;
        }
        public java.util.Map<String, String> getModelParams() {
            return this.modelParams;
        }

        public DescribeAvailableModelsResponseBodyItems setModelSeries(String modelSeries) {
            this.modelSeries = modelSeries;
            return this;
        }
        public String getModelSeries() {
            return this.modelSeries;
        }

        public DescribeAvailableModelsResponseBodyItems setModelSpec(String modelSpec) {
            this.modelSpec = modelSpec;
            return this;
        }
        public String getModelSpec() {
            return this.modelSpec;
        }

        public DescribeAvailableModelsResponseBodyItems setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public DescribeAvailableModelsResponseBodyItems setOssPath(String ossPath) {
            this.ossPath = ossPath;
            return this;
        }
        public String getOssPath() {
            return this.ossPath;
        }

        public DescribeAvailableModelsResponseBodyItems setPfsInstanceId(String pfsInstanceId) {
            this.pfsInstanceId = pfsInstanceId;
            return this;
        }
        public String getPfsInstanceId() {
            return this.pfsInstanceId;
        }

        public DescribeAvailableModelsResponseBodyItems setPfsPath(String pfsPath) {
            this.pfsPath = pfsPath;
            return this;
        }
        public String getPfsPath() {
            return this.pfsPath;
        }

        public DescribeAvailableModelsResponseBodyItems setPublicWeightId(String publicWeightId) {
            this.publicWeightId = publicWeightId;
            return this;
        }
        public String getPublicWeightId() {
            return this.publicWeightId;
        }

        public DescribeAvailableModelsResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeAvailableModelsResponseBodyItems setRegistrationVersion(String registrationVersion) {
            this.registrationVersion = registrationVersion;
            return this;
        }
        public String getRegistrationVersion() {
            return this.registrationVersion;
        }

        public DescribeAvailableModelsResponseBodyItems setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public DescribeAvailableModelsResponseBodyItems setSupportedGpuModels(java.util.List<String> supportedGpuModels) {
            this.supportedGpuModels = supportedGpuModels;
            return this;
        }
        public java.util.List<String> getSupportedGpuModels() {
            return this.supportedGpuModels;
        }

        public DescribeAvailableModelsResponseBodyItems setTuneArch(String tuneArch) {
            this.tuneArch = tuneArch;
            return this;
        }
        public String getTuneArch() {
            return this.tuneArch;
        }

    }

}
