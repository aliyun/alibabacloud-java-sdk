// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardMaterialGenerateRequest extends TeaModel {
    /**
     * <p>The generation type.</p>
     * 
     * <strong>example:</strong>
     * <p>generateType</p>
     */
    @NameInMap("GenerateType")
    public String generateType;

    /**
     * <p>The list of target material IDs as a JSON array string. All IDs must exist in the materials[] array of the storyboard. Only materials with sourceType set to ai_generated and containing a description or prompt can be submitted. Materials of the asset type are rejected. The operation is idempotent for each object: materials that are already being generated are not submitted again.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;[&quot;mat_001&quot;,&quot;mat_002&quot;]&quot;</p>
     */
    @NameInMap("MaterialIds")
    public String materialIds;

    /**
     * <p>The storyboard ID.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static SubmitStoryboardMaterialGenerateRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardMaterialGenerateRequest self = new SubmitStoryboardMaterialGenerateRequest();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardMaterialGenerateRequest setGenerateType(String generateType) {
        this.generateType = generateType;
        return this;
    }
    public String getGenerateType() {
        return this.generateType;
    }

    public SubmitStoryboardMaterialGenerateRequest setMaterialIds(String materialIds) {
        this.materialIds = materialIds;
        return this;
    }
    public String getMaterialIds() {
        return this.materialIds;
    }

    public SubmitStoryboardMaterialGenerateRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
