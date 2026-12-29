// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ImageScore extends TeaModel {
    /**
     * <p>The overall quality score of the image. This score is automatically evaluated by AI and is primarily based on subjective aesthetics. It is affected by multiple factors such as composition, brightness, contrast, color, and clarity. The value ranges from 0 to 1. A higher value indicates better quality.</p>
     * 
     * <strong>example:</strong>
     * <p>0.736</p>
     */
    @NameInMap("OverallQualityScore")
    public Float overallQualityScore;

    public static ImageScore build(java.util.Map<String, ?> map) throws Exception {
        ImageScore self = new ImageScore();
        return TeaModel.build(map, self);
    }

    public ImageScore setOverallQualityScore(Float overallQualityScore) {
        this.overallQualityScore = overallQualityScore;
        return this;
    }
    public Float getOverallQualityScore() {
        return this.overallQualityScore;
    }

}
