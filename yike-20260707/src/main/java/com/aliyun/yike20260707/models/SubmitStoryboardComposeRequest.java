// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardComposeRequest extends TeaModel {
    /**
     * <p>The composition parameters in JSON string format. This parameter is optional. Fields:</p>
     * <ul>
     * <li>subtitleParams (Object): The subtitle parameter object, which is passed through to the engine as-is.</li>
     * <li>bgmUrl (String): The URL of the background music. The URL must start with http:// or https:// and be no more than 2,048 characters in length. Otherwise, the request is rejected.</li>
     * <li>shotIds (Array): The array of shot IDs that participate in the composition and their sequence. By default, all completed shots are used. If this field is specified, each item must be a completed shot that has the status of completed and video artifacts generated. Otherwise, the request is rejected.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;bgmUrl&quot;:&quot;<a href="https://example.com/bgm.mp3%5C%22,%5C%22shotIds%5C%22:%5B%5C%22shot_001%5C%22,%5C%22shot_002%5C%22%5D%7D">https://example.com/bgm.mp3\&quot;,\&quot;shotIds\&quot;:[\&quot;shot_001\&quot;,\&quot;shot_002\&quot;]}</a>&quot;</p>
     */
    @NameInMap("ComposeParams")
    public String composeParams;

    /**
     * <p>The storyboard ID.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static SubmitStoryboardComposeRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardComposeRequest self = new SubmitStoryboardComposeRequest();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardComposeRequest setComposeParams(String composeParams) {
        this.composeParams = composeParams;
        return this;
    }
    public String getComposeParams() {
        return this.composeParams;
    }

    public SubmitStoryboardComposeRequest setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
