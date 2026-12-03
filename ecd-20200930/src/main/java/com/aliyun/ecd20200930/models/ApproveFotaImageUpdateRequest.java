// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ApproveFotaImageUpdateRequest extends TeaModel {
    /**
     * <p>The image ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>m-gx2x1dhsmusr2****</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the image FOTA upgrade task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>aot-c4khwrp9ocml4****</p>
     */
    @NameInMap("TaskUid")
    public String taskUid;

    public static ApproveFotaImageUpdateRequest build(java.util.Map<String, ?> map) throws Exception {
        ApproveFotaImageUpdateRequest self = new ApproveFotaImageUpdateRequest();
        return TeaModel.build(map, self);
    }

    public ApproveFotaImageUpdateRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public ApproveFotaImageUpdateRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ApproveFotaImageUpdateRequest setTaskUid(String taskUid) {
        this.taskUid = taskUid;
        return this;
    }
    public String getTaskUid() {
        return this.taskUid;
    }

}
