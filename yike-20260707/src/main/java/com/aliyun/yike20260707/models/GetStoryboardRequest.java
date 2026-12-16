// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetStoryboardRequest extends TeaModel {
    /**
     * <p>The ID of the storyboard. This ID is returned by the CreateStoryboard operation and serves as the unique identifier for the storyboard.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static GetStoryboardRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStoryboardRequest self = new GetStoryboardRequest();
        return TeaModel.build(map, self);
    }

    public GetStoryboardRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
