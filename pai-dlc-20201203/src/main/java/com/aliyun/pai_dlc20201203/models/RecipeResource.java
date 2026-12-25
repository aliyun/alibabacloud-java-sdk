// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RecipeResource extends TeaModel {
    /**
     * <p>资源池类型，取值：train / eval / inference；留空则由存储层按所属槽位默认，训练子表的 TrainResource 必须为 train、InferenceResource 必须为 inference，评测子表的资源必须为 eval，不允许跨类型共享</p>
     * 
     * <strong>example:</strong>
     * <p>train</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>资源规格 JSON 数组，采用 CustomJob 资源形状（扁平的 pod_count / ecs_spec / cpu / memory / gpu / gpu_type / shared_memory / quota_id）；原样透传，必填。当前由 Recipe 启动 RLJob 的路径只消费单个 train 规格、单一配额且不支持 ecs_spec，多规格 / 多配额 / ecs_spec 需待 RLJob 侧开放</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;PodCount&quot;:1,&quot;CPU&quot;:&quot;4&quot;,&quot;Memory&quot;:&quot;8Gi&quot;,&quot;GPU&quot;:&quot;1&quot;,&quot;GPUType&quot;:&quot;A100&quot;,&quot;QuotaId&quot;:&quot;quotag2uo09dyp40&quot;}]</p>
     */
    @NameInMap("Specs")
    public java.util.List<RecipeSpec> specs;

    public static RecipeResource build(java.util.Map<String, ?> map) throws Exception {
        RecipeResource self = new RecipeResource();
        return TeaModel.build(map, self);
    }

    public RecipeResource setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public RecipeResource setSpecs(java.util.List<RecipeSpec> specs) {
        this.specs = specs;
        return this;
    }
    public java.util.List<RecipeSpec> getSpecs() {
        return this.specs;
    }

}
