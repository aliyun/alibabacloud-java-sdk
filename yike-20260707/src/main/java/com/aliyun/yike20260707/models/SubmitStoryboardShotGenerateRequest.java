// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardShotGenerateRequest extends TeaModel {
    /**
     * <p>For short drama generation, an empty string or an omitted value indicates parallel generation. The value serial indicates one-click continuous shot generation for all shots in the storyboard. This field can be omitted during fix operations. If explicitly specified, the value must match the mode of the source quality inspection task.</p>
     * 
     * <strong>example:</strong>
     * <p>serial</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The composite task parameters for short drama generation, formatted as a JSON object string. Set action=review to enable quality inspection, or action=fix to perform fix operations. For fix operations, the issues field is required. Each item in issues must contain a shotId and a non-empty array of problemId strings. You can use sourceJobId to specify the job ID of the source quality inspection. The requestToken parameter can be used to deduplicate composite tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;action&quot;:&quot;review&quot;,&quot;requestToken&quot;:&quot;review-001&quot;}</p>
     */
    @NameInMap("Params")
    public String params;

    /**
     * <p>Required for parallel generation. The IDs of the shots to generate. All specified IDs must exist in the shots[] array of the storyboard. If any ID does not exist, the entire batch is rejected. Shots that are already being generated are included in the batch without duplicate submissions. Omit this field for serial generation and fix operations.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;[&quot;shot_001&quot;,&quot;shot_002&quot;]&quot;</p>
     */
    @NameInMap("ShotIds")
    public String shotIds;

    /**
     * <p>The storyboard ID.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static SubmitStoryboardShotGenerateRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardShotGenerateRequest self = new SubmitStoryboardShotGenerateRequest();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardShotGenerateRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public SubmitStoryboardShotGenerateRequest setParams(String params) {
        this.params = params;
        return this;
    }
    public String getParams() {
        return this.params;
    }

    public SubmitStoryboardShotGenerateRequest setShotIds(String shotIds) {
        this.shotIds = shotIds;
        return this;
    }
    public String getShotIds() {
        return this.shotIds;
    }

    public SubmitStoryboardShotGenerateRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
