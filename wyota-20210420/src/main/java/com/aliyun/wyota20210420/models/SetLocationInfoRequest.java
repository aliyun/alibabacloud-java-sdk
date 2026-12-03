// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class SetLocationInfoRequest extends TeaModel {
    /**
     * <p>The location remark set for the terminal.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou</p>
     */
    @NameInMap("LocationInfo")
    public String locationInfo;

    /**
     * <p>The serial number of the hardware terminal for which to set the location remark.</p>
     * 
     * <strong>example:</strong>
     * <p>ODN49YQCPQYC****</p>
     */
    @NameInMap("SerialNumber")
    public String serialNumber;

    public static SetLocationInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        SetLocationInfoRequest self = new SetLocationInfoRequest();
        return TeaModel.build(map, self);
    }

    public SetLocationInfoRequest setLocationInfo(String locationInfo) {
        this.locationInfo = locationInfo;
        return this;
    }
    public String getLocationInfo() {
        return this.locationInfo;
    }

    public SetLocationInfoRequest setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
        return this;
    }
    public String getSerialNumber() {
        return this.serialNumber;
    }

}
