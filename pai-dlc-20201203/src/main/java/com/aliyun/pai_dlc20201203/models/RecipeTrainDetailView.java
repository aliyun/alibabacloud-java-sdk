// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RecipeTrainDetailView extends TeaModel {
    /**
     * <p>训练启动命令</p>
     * 
     * <strong>example:</strong>
     * <p>python -m verl.trainer.main_ppo</p>
     */
    @NameInMap("Command")
    public String command;

    /**
     * <p>训练子表行 ID，恒为具体解析出的行</p>
     * 
     * <strong>example:</strong>
     * <p>2001</p>
     */
    @NameInMap("DetailId")
    public Long detailId;

    /**
     * <p>训练子表的模板环境变量，map&lt;string,string&gt;，含值全量回显（不脱敏）；因此模板内不得存放凭据。为空表示模板不设环境变量；建作业时与请求 Envs 按 key 合并且同名以请求为准</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;PYTHONPATH&quot;:&quot;/workspace/verl&quot;}</p>
     */
    @NameInMap("Envs")
    public java.util.Map<String, String> envs;

    /**
     * <p>训练镜像，digest 固定</p>
     * 
     * <strong>example:</strong>
     * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>推理侧（rollout）镜像，digest 固定；仅 TrainerMode=SeparateAsync 时被建作业消费，为空表示模板未提供推理侧镜像</p>
     * 
     * <strong>example:</strong>
     * <p>registry.example.com/rls/sglang@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("InferenceImage")
    public String inferenceImage;

    /**
     * <p>推理侧框架默认参数层，原始 JSON 对象回显；仅 TrainerMode=SeparateAsync 时参与合并并压过 TrainingParamsJson，其余形态下回显但不生效</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;actor_rollout_ref.rollout.name&quot;:&quot;sglang&quot;,&quot;trainer.disaggregated.enable&quot;:true}</p>
     */
    @NameInMap("InferenceParamsJson")
    public java.util.Map<String, ?> inferenceParamsJson;

    /**
     * <p>已解析的推理侧资源池（inference 类型）；仅 TrainerMode=SeparateAsync 时被建作业消费，为空表示模板未提供推理侧资源</p>
     */
    @NameInMap("InferenceResource")
    public RecipeResourceView inferenceResource;

    /**
     * <p>是否由平台显式发布为共享默认训练子表。解析先查当前工作空间默认，再回退官方预置发布的公共默认。false 为私有明细；其他空空间明细不会自动作为公共默认。继承仍需当前操作工作空间 RAM 权限。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsDefaultDetail")
    public Boolean isDefaultDetail;

    /**
     * <p>子表所属模型名</p>
     * 
     * <strong>example:</strong>
     * <p>qwen</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>配置渲染器，取值：hydra</p>
     * 
     * <strong>example:</strong>
     * <p>hydra</p>
     */
    @NameInMap("Renderer")
    public String renderer;

    /**
     * <p>预计运行时长（分钟）；0 表示模板不表态，作业不设运行时长上限</p>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("RuntimeMinutes")
    public Integer runtimeMinutes;

    /**
     * <p>默认 checkpoint 保存间隔步数；-1 表示不保存</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("SaveIntervalStepsDefault")
    public Integer saveIntervalStepsDefault;

    /**
     * <p>已解析的训练侧资源池</p>
     */
    @NameInMap("TrainResource")
    public RecipeResourceView trainResource;

    /**
     * <p>训推执行形态，取值：Sync / ColocateAsync / SeparateAsync</p>
     * 
     * <strong>example:</strong>
     * <p>Sync</p>
     */
    @NameInMap("TrainerMode")
    public String trainerMode;

    /**
     * <p>训练侧框架默认参数层，原始 JSON 对象回显</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;algorithm.adv_estimator&quot;:&quot;gae&quot;}</p>
     */
    @NameInMap("TrainingParamsJson")
    public java.util.Map<String, ?> trainingParamsJson;

    public static RecipeTrainDetailView build(java.util.Map<String, ?> map) throws Exception {
        RecipeTrainDetailView self = new RecipeTrainDetailView();
        return TeaModel.build(map, self);
    }

    public RecipeTrainDetailView setCommand(String command) {
        this.command = command;
        return this;
    }
    public String getCommand() {
        return this.command;
    }

    public RecipeTrainDetailView setDetailId(Long detailId) {
        this.detailId = detailId;
        return this;
    }
    public Long getDetailId() {
        return this.detailId;
    }

    public RecipeTrainDetailView setEnvs(java.util.Map<String, String> envs) {
        this.envs = envs;
        return this;
    }
    public java.util.Map<String, String> getEnvs() {
        return this.envs;
    }

    public RecipeTrainDetailView setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public RecipeTrainDetailView setInferenceImage(String inferenceImage) {
        this.inferenceImage = inferenceImage;
        return this;
    }
    public String getInferenceImage() {
        return this.inferenceImage;
    }

    public RecipeTrainDetailView setInferenceParamsJson(java.util.Map<String, ?> inferenceParamsJson) {
        this.inferenceParamsJson = inferenceParamsJson;
        return this;
    }
    public java.util.Map<String, ?> getInferenceParamsJson() {
        return this.inferenceParamsJson;
    }

    public RecipeTrainDetailView setInferenceResource(RecipeResourceView inferenceResource) {
        this.inferenceResource = inferenceResource;
        return this;
    }
    public RecipeResourceView getInferenceResource() {
        return this.inferenceResource;
    }

    public RecipeTrainDetailView setIsDefaultDetail(Boolean isDefaultDetail) {
        this.isDefaultDetail = isDefaultDetail;
        return this;
    }
    public Boolean getIsDefaultDetail() {
        return this.isDefaultDetail;
    }

    public RecipeTrainDetailView setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public RecipeTrainDetailView setRenderer(String renderer) {
        this.renderer = renderer;
        return this;
    }
    public String getRenderer() {
        return this.renderer;
    }

    public RecipeTrainDetailView setRuntimeMinutes(Integer runtimeMinutes) {
        this.runtimeMinutes = runtimeMinutes;
        return this;
    }
    public Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

    public RecipeTrainDetailView setSaveIntervalStepsDefault(Integer saveIntervalStepsDefault) {
        this.saveIntervalStepsDefault = saveIntervalStepsDefault;
        return this;
    }
    public Integer getSaveIntervalStepsDefault() {
        return this.saveIntervalStepsDefault;
    }

    public RecipeTrainDetailView setTrainResource(RecipeResourceView trainResource) {
        this.trainResource = trainResource;
        return this;
    }
    public RecipeResourceView getTrainResource() {
        return this.trainResource;
    }

    public RecipeTrainDetailView setTrainerMode(String trainerMode) {
        this.trainerMode = trainerMode;
        return this;
    }
    public String getTrainerMode() {
        return this.trainerMode;
    }

    public RecipeTrainDetailView setTrainingParamsJson(java.util.Map<String, ?> trainingParamsJson) {
        this.trainingParamsJson = trainingParamsJson;
        return this;
    }
    public java.util.Map<String, ?> getTrainingParamsJson() {
        return this.trainingParamsJson;
    }

}
