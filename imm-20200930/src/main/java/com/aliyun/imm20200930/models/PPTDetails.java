// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class PPTDetails extends TeaModel {
    @NameInMap("ImagePath")
    public String imagePath;

    @NameInMap("PPTShotIndex")
    public Long PPTShotIndex;

    @NameInMap("StartTime")
    public Long startTime;

    public static PPTDetails build(java.util.Map<String, ?> map) throws Exception {
        PPTDetails self = new PPTDetails();
        return TeaModel.build(map, self);
    }

    public PPTDetails setImagePath(String imagePath) {
        this.imagePath = imagePath;
        return this;
    }
    public String getImagePath() {
        return this.imagePath;
    }

    public PPTDetails setPPTShotIndex(Long PPTShotIndex) {
        this.PPTShotIndex = PPTShotIndex;
        return this;
    }
    public Long getPPTShotIndex() {
        return this.PPTShotIndex;
    }

    public PPTDetails setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
