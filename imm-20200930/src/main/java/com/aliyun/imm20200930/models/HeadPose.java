// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class HeadPose extends TeaModel {
    /**
     * <p>The pitch angle of the face. Valid values range from -180 to 180 degrees. The recommended reliable range is -30 to 30 degrees.</p>
     * 
     * <strong>example:</strong>
     * <p>18.385589599609375</p>
     */
    @NameInMap("Pitch")
    public Float pitch;

    /**
     * <p>The roll angle. Valid values range from -180 to 180 degrees. The recommended reliable range is -45 to 45 degrees.</p>
     * 
     * <strong>example:</strong>
     * <p>4.204030513763428</p>
     */
    @NameInMap("Roll")
    public Float roll;

    /**
     * <p>The yaw angle of the face. Valid values range from -180 to 180 degrees. The recommended reliable range is -80 to 80 degrees.</p>
     * 
     * <strong>example:</strong>
     * <p>2.4945924282073975</p>
     */
    @NameInMap("Yaw")
    public Float yaw;

    public static HeadPose build(java.util.Map<String, ?> map) throws Exception {
        HeadPose self = new HeadPose();
        return TeaModel.build(map, self);
    }

    public HeadPose setPitch(Float pitch) {
        this.pitch = pitch;
        return this;
    }
    public Float getPitch() {
        return this.pitch;
    }

    public HeadPose setRoll(Float roll) {
        this.roll = roll;
        return this;
    }
    public Float getRoll() {
        return this.roll;
    }

    public HeadPose setYaw(Float yaw) {
        this.yaw = yaw;
        return this;
    }
    public Float getYaw() {
        return this.yaw;
    }

}
