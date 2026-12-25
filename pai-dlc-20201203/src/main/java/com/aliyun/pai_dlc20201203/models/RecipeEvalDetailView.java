// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RecipeEvalDetailView extends TeaModel {
    /**
     * <p>评测启动命令</p>
     * 
     * <strong>example:</strong>
     * <p>python -m verl.trainer.main_ppo val_only=true</p>
     */
    @NameInMap("Command")
    public String command;

    /**
     * <p>评测子表行 ID，恒为具体解析出的行</p>
     * 
     * <strong>example:</strong>
     * <p>3001</p>
     */
    @NameInMap("DetailId")
    public Long detailId;

    /**
     * <p>评测子表的模板环境变量，map&lt;string,string&gt;，含值全量回显（不脱敏）；因此模板内不得存放凭据。Mode=Eval 的作业取本子表的值，与训练子表各自独立</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;PYTHONPATH&quot;:&quot;/opt/eval/verl&quot;}</p>
     */
    @NameInMap("Envs")
    public java.util.Map<String, String> envs;

    /**
     * <p>评测镜像，digest 固定</p>
     * 
     * <strong>example:</strong>
     * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>是否由平台显式发布为共享默认评测子表。解析先查当前工作空间默认，再回退官方预置发布的公共默认。false 为私有明细；其他空空间明细不会自动作为公共默认。继承仍需当前操作工作空间 RAM 权限。</p>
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
     * <p>框架默认参数层，原始 JSON 对象回显</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;data.val_files&quot;:[&quot;/mnt/input/gsm8k/test.parquet&quot;]}</p>
     */
    @NameInMap("ParamsJson")
    public java.util.Map<String, ?> paramsJson;

    /**
     * <p>配置渲染器，取值：hydra</p>
     * 
     * <strong>example:</strong>
     * <p>hydra</p>
     */
    @NameInMap("Renderer")
    public String renderer;

    /**
     * <p>已解析的评测资源池</p>
     */
    @NameInMap("Resource")
    public RecipeResourceView resource;

    /**
     * <p>预计运行时长（分钟）；0 表示模板不表态，作业不设运行时长上限</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("RuntimeMinutes")
    public Integer runtimeMinutes;

    public static RecipeEvalDetailView build(java.util.Map<String, ?> map) throws Exception {
        RecipeEvalDetailView self = new RecipeEvalDetailView();
        return TeaModel.build(map, self);
    }

    public RecipeEvalDetailView setCommand(String command) {
        this.command = command;
        return this;
    }
    public String getCommand() {
        return this.command;
    }

    public RecipeEvalDetailView setDetailId(Long detailId) {
        this.detailId = detailId;
        return this;
    }
    public Long getDetailId() {
        return this.detailId;
    }

    public RecipeEvalDetailView setEnvs(java.util.Map<String, String> envs) {
        this.envs = envs;
        return this;
    }
    public java.util.Map<String, String> getEnvs() {
        return this.envs;
    }

    public RecipeEvalDetailView setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public RecipeEvalDetailView setIsDefaultDetail(Boolean isDefaultDetail) {
        this.isDefaultDetail = isDefaultDetail;
        return this;
    }
    public Boolean getIsDefaultDetail() {
        return this.isDefaultDetail;
    }

    public RecipeEvalDetailView setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public RecipeEvalDetailView setParamsJson(java.util.Map<String, ?> paramsJson) {
        this.paramsJson = paramsJson;
        return this;
    }
    public java.util.Map<String, ?> getParamsJson() {
        return this.paramsJson;
    }

    public RecipeEvalDetailView setRenderer(String renderer) {
        this.renderer = renderer;
        return this;
    }
    public String getRenderer() {
        return this.renderer;
    }

    public RecipeEvalDetailView setResource(RecipeResourceView resource) {
        this.resource = resource;
        return this;
    }
    public RecipeResourceView getResource() {
        return this.resource;
    }

    public RecipeEvalDetailView setRuntimeMinutes(Integer runtimeMinutes) {
        this.runtimeMinutes = runtimeMinutes;
        return this;
    }
    public Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

}
