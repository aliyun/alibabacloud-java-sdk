// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class UpdateStoryboardMaterialRequest extends TeaModel {
    /**
     * <p>The material information.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;materialType&quot;:&quot;image&quot;,&quot;sourceType&quot;:&quot;asset&quot;,&quot;assetUrl&quot;:&quot;<a href="http://aiacs.idlbv65r.prod.xaliyun.com/probe2.png%5C%22%7D%5D">http://aiacs.idlbv65r.prod.xaliyun.com/probe2.png\&quot;}]</a></p>
     */
    @NameInMap("Materials")
    public String materials;

    /**
     * <p>The storyboard ID.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static UpdateStoryboardMaterialRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateStoryboardMaterialRequest self = new UpdateStoryboardMaterialRequest();
        return TeaModel.build(map, self);
    }

    public UpdateStoryboardMaterialRequest setMaterials(String materials) {
        this.materials = materials;
        return this;
    }
    public String getMaterials() {
        return this.materials;
    }

    public UpdateStoryboardMaterialRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
