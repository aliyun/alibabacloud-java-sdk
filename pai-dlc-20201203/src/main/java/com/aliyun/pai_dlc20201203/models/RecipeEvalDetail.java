// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RecipeEvalDetail extends TeaModel {
    /**
     * <p>评测启动命令（argv 形态）。选填：留空表示模板不表态，建作业时由调用方供给；参数层的字符串型 pai.entrypoint（模块形态）优先于本字段，此时 Command 存而不生效</p>
     * 
     * <strong>example:</strong>
     * <p>python -m verl.trainer.main_ppo val_only=true</p>
     */
    @NameInMap("Command")
    public String command;

    /**
     * <p>模板环境变量，map&lt;string,string&gt;；评测作业取本子表的值（与训练子表各自独立，因为两侧镜像不同）。建作业时与请求的 Envs 按 key 合并，同名以请求为准；禁止放入凭据，以 <em>PAI_PRIVATE_ENV</em> 开头的名字会被拒</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;PYTHONPATH&quot;:&quot;/opt/eval/verl&quot;}</p>
     */
    @NameInMap("Envs")
    public java.util.Map<String, String> envs;

    /**
     * <p>评测镜像。选填：留空表示模板不表态，建作业时由调用方供给。填写时必须固定到 sha256 摘要（name@sha256:&lt;64 位十六进制&gt;）或显式 tag（name:tag）；裸镜像名（隐式 :latest）会被拒绝</p>
     * 
     * <strong>example:</strong>
     * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>仅平台调用方可置 true，且仍须通过本次 WorkspaceId 的 RAM 鉴权。custom 发布的默认限其工作空间；官方 preset 发布的默认不绑定用户空间，作为公共官方回退。继承先查当前空间默认，再回退公共官方默认。false 为普通明细，不参加默认继承，但通过来源 Recipe 的读取鉴权后仍可按 ID 引用；其他空空间明细不会自动公开。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsDefaultDetail")
    public Boolean isDefaultDetail;

    /**
     * <p>子表所属模型名；留空则继承主行 Model</p>
     * 
     * <strong>example:</strong>
     * <p>qwen</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>框架默认参数层，原始 JSON 对象；作为默认值层，创建时不做保留键校验，出现时必须是合法 JSON</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;data.val_files&quot;:[&quot;/mnt/input/gsm8k/test.parquet&quot;]}</p>
     */
    @NameInMap("ParamsJson")
    public java.util.Map<String, ?> paramsJson;

    /**
     * <p>配置渲染器，取值：hydra；一期仅实现 hydra，留空即默认</p>
     * 
     * <strong>example:</strong>
     * <p>hydra</p>
     */
    @NameInMap("Renderer")
    public String renderer;

    /**
     * <p>内联资源池；与 ResourceId 二选一，内联资源必须为 eval 类型。引用既有池时须满足来源 Recipe 的工作空间范围和读取权限。</p>
     */
    @NameInMap("Resource")
    public RecipeResource resource;

    /**
     * <p>引用既有评测资源池行 ID；与 Resource 二选一，不存在返回 Recipe.InvalidParameter（400），原有资源类型校验保持。该行须从当前租户及工作空间的来源 Recipe 或公共官方来源 Recipe 到达，同时通过本次 paidlc:CreateRecipe 与来源 paidlc:GetRecipe 鉴权；同一行的任一可读来源即可，无需 SourceRecipeId。</p>
     * 
     * <strong>example:</strong>
     * <p>1002</p>
     */
    @NameInMap("ResourceId")
    public Long resourceId;

    /**
     * <p>预计运行时长（分钟），须 &gt;= 0；0 与缺省均表示模板不表态，作业不设运行时长上限（无平台默认值）</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("RuntimeMinutes")
    public Integer runtimeMinutes;

    public static RecipeEvalDetail build(java.util.Map<String, ?> map) throws Exception {
        RecipeEvalDetail self = new RecipeEvalDetail();
        return TeaModel.build(map, self);
    }

    public RecipeEvalDetail setCommand(String command) {
        this.command = command;
        return this;
    }
    public String getCommand() {
        return this.command;
    }

    public RecipeEvalDetail setEnvs(java.util.Map<String, String> envs) {
        this.envs = envs;
        return this;
    }
    public java.util.Map<String, String> getEnvs() {
        return this.envs;
    }

    public RecipeEvalDetail setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public RecipeEvalDetail setIsDefaultDetail(Boolean isDefaultDetail) {
        this.isDefaultDetail = isDefaultDetail;
        return this;
    }
    public Boolean getIsDefaultDetail() {
        return this.isDefaultDetail;
    }

    public RecipeEvalDetail setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public RecipeEvalDetail setParamsJson(java.util.Map<String, ?> paramsJson) {
        this.paramsJson = paramsJson;
        return this;
    }
    public java.util.Map<String, ?> getParamsJson() {
        return this.paramsJson;
    }

    public RecipeEvalDetail setRenderer(String renderer) {
        this.renderer = renderer;
        return this;
    }
    public String getRenderer() {
        return this.renderer;
    }

    public RecipeEvalDetail setResource(RecipeResource resource) {
        this.resource = resource;
        return this;
    }
    public RecipeResource getResource() {
        return this.resource;
    }

    public RecipeEvalDetail setResourceId(Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public Long getResourceId() {
        return this.resourceId;
    }

    public RecipeEvalDetail setRuntimeMinutes(Integer runtimeMinutes) {
        this.runtimeMinutes = runtimeMinutes;
        return this;
    }
    public Integer getRuntimeMinutes() {
        return this.runtimeMinutes;
    }

}
