// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class UpdateStoryboardShotRequest extends TeaModel {
    /**
     * <p>The new planned duration of the shot in integer seconds. Valid values: 3 to 30. This parameter is optional. If you do not specify this parameter, the original duration is retained, because updating the description usually does not require changing the duration. <strong>If the duration changes, you must specify this parameter.</strong> Non-numeric or out-of-range values are rejected.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("DurationSeconds")
    public String durationSeconds;

    /**
     * <p>The new natural language description of the shot. The description must be 2,048 characters or fewer and cannot be empty. This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Close-up: The product is squeezed onto the back of the hand, showcasing its refreshing texture</p>
     */
    @NameInMap("ShotDesc")
    public String shotDesc;

    /**
     * <p>The ID of the shot to update. The shot must already exist in the shots[] array of the storyboard. Otherwise, the request is rejected. You can obtain this ID from the shotId field in the shots[] array returned by GetStoryboard.</p>
     * 
     * <strong>example:</strong>
     * <p>shot_00x</p>
     */
    @NameInMap("ShotId")
    public String shotId;

    /**
     * <p>The storyboard ID.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static UpdateStoryboardShotRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateStoryboardShotRequest self = new UpdateStoryboardShotRequest();
        return TeaModel.build(map, self);
    }

    public UpdateStoryboardShotRequest setDurationSeconds(String durationSeconds) {
        this.durationSeconds = durationSeconds;
        return this;
    }
    public String getDurationSeconds() {
        return this.durationSeconds;
    }

    public UpdateStoryboardShotRequest setShotDesc(String shotDesc) {
        this.shotDesc = shotDesc;
        return this;
    }
    public String getShotDesc() {
        return this.shotDesc;
    }

    public UpdateStoryboardShotRequest setShotId(String shotId) {
        this.shotId = shotId;
        return this;
    }
    public String getShotId() {
        return this.shotId;
    }

    public UpdateStoryboardShotRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
